class Twitter {
    private static int globalTimestamp = 0;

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
    
    public List<Integer> getNewsFeed(int userId) {
        List<Tweet> allTweetsInFeed = new ArrayList<>();
        List<Tweet> tweetsByUser = userTweets.getOrDefault(userId, Collections.emptyList());

        for (Tweet tweet: tweetsByUser) {
            allTweetsInFeed.add(tweet);
        }

        Set<Integer>following = userFollowing.getOrDefault(userId, Collections.emptySet());
           for (int followingUser: following) {
            List<Tweet> tweetsByFollowingUser = userTweets.get(followingUser);
            for (Tweet tweet: tweetsByFollowingUser) {
               allTweetsInFeed.add(tweet);
            }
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
        Set<Integer> followees = userFollowing.getOrDefault(followerId, Collections.emptySet());
        if (followees.contains(followeeId)) {
            followees.remove(followeeId);
        }
        
    }
}
