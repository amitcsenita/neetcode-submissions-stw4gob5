class Twitter {
    private int globalTimestamp = 0;

    class Tweet {
        int userId;
        int tweetId;
        int timestamp;

        Tweet (int userId, int tweetId, int timestamp) {
           this.userId = userId;
           this.tweetId = tweetId;
           this.timestamp = timestamp;
        }
        int getTweetId() {
            return tweetId;
        }
    }



    Map<Integer, List<Tweet>> userTweets;
    Map<Integer, Set<Integer>>userFollowing;

    public Twitter() {
        userTweets = new HashMap<>();
        userFollowing = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        Tweet newTweet = new Tweet(userId, tweetId, globalTimestamp++);
        if (userTweets.get(userId) == null) {
            List<Tweet>tweets = new ArrayList<>();
            tweets.add(newTweet);
            userTweets.put(userId, tweets);
        } else {
            userTweets.get(userId).add(newTweet);
        }
    }

    private static class FeedEntry {
        Tweet tweet;
        List<Tweet> sourceTweets;
        int indexInSourceTweets;

        FeedEntry(Tweet tweet, List<Tweet> sourceTweets, int indexInSourceTweets) {
            this.tweet = tweet;
            this.sourceTweets = sourceTweets;
            this.indexInSourceTweets = indexInSourceTweets;
        }
    }

    public List<Integer> getNewsFeed(int userId) {
        Set<Integer> sourceUserIds = new HashSet<>(userFollowing.getOrDefault(userId, Collections.emptySet()));
        sourceUserIds.add(userId);

        PriorityQueue<FeedEntry>feedEntries = new PriorityQueue<>(
            (firstFeedEntry, secondFeedEntry) -> Integer.compare(secondFeedEntry.tweet.timestamp, firstFeedEntry.tweet.timestamp)
        );

        for (int user: sourceUserIds) {
            if (userTweets.get(user) == null) continue;
            if (userTweets.get(user).size() >= 1) {
                List<Tweet> tweets =  userTweets.get(user);
                int totalTweets = tweets.size();
                Tweet latestTweet = tweets.get(totalTweets - 1);
                FeedEntry feedEntry = new FeedEntry(latestTweet, tweets, totalTweets - 1);
                feedEntries.offer(feedEntry);
            }
        }

        List<Integer> newsFeed = new ArrayList<>();
        while (newsFeed.size() < 10 && !feedEntries.isEmpty()) {
            FeedEntry topEntry = feedEntries.poll();
            if (topEntry.indexInSourceTweets >= 1) {
              int nextSourceIndex =  topEntry.indexInSourceTweets - 1;
              Tweet tweet = topEntry.sourceTweets.get(nextSourceIndex);
              FeedEntry newFeedEntry = new FeedEntry(tweet,  topEntry.sourceTweets, nextSourceIndex);
              feedEntries.offer(newFeedEntry);
            }
            newsFeed.add(topEntry.tweet.tweetId);
        }

        return newsFeed;
    }
    
    public List<Integer> getNewsFeedOld(int userId) {
        List<Tweet> allTweetsInFeed = new ArrayList<>();
        List<Tweet> tweetsByUser = userTweets.getOrDefault(userId, Collections.emptyList());

        for (Tweet tweet: tweetsByUser) {
            allTweetsInFeed.add(tweet);
        }

        Set<Integer>following = userFollowing.getOrDefault(userId, Collections.emptySet());
        for (int followingUser: following) {
             allTweetsInFeed.addAll(userTweets.getOrDefault(followingUser, Collections.emptyList()));
        }
        
        allTweetsInFeed.sort (
            (firstTweet, secondTweet) -> Integer.compare(secondTweet.timestamp,  firstTweet.timestamp)
        );

        int count = 0;
        List<Integer>feed = new ArrayList<>();
        while ( count < allTweetsInFeed.size() && count < 10) {
           Tweet tweet = allTweetsInFeed.get(count);
           feed.add(tweet.getTweetId());
           count++;
        }
        return feed;
    }
    
    public void follow(int followerId, int followeeId) {
         if (userFollowing.get(followerId) == null) {
            Set<Integer>followees = new HashSet<>();
            followees.add(followeeId);
            userFollowing.put(followerId, followees);
        } else {
            userFollowing.get(followerId).add(followeeId);
        }
        
    }
    
    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followees = userFollowing.get(followerId);
        if (followees != null) {
            followees.remove(followeeId);
        }
        
    }
}
