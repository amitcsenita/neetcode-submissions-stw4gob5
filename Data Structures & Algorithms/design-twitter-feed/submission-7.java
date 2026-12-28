

class Twitter {

    private static final int MAX_FEED_SIZE = 10;

    // Monotonically increasing sequence number for tweet ordering.
    private long nextTimestamp = 0;

    // Each user's tweets are stored oldest to newest.
    private final Map<Integer, List<Tweet>> tweetsByUser;

    // Each user follows a set of other users.
    private final Map<Integer, Set<Integer>> followeesByUser;

    // Immutable tweet data. No enclosing Twitter instance needed.
    private static class Tweet {
        final int tweetId;
        final long timestamp;

        Tweet(int tweetId, long timestamp) {
            this.tweetId = tweetId;
            this.timestamp = timestamp;
        }
    }

    // One candidate from a user's chronological tweet list.
    // Retains enough information to locate the next older tweet.
    private static class FeedEntry {
        final Tweet tweet;
        final List<Tweet> sourceTweets;
        final int indexInSourceTweets;

        FeedEntry(
            Tweet tweet,
            List<Tweet> sourceTweets,
            int indexInSourceTweets
        ) {
            this.tweet = tweet;
            this.sourceTweets = sourceTweets;
            this.indexInSourceTweets = indexInSourceTweets;
        }
    }

    public Twitter() {
        tweetsByUser = new HashMap<>();
        followeesByUser = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        Tweet newTweet = new Tweet(tweetId, nextTimestamp++);

        tweetsByUser
            .computeIfAbsent(userId, id -> new ArrayList<>())
            .add(newTweet);
    }

    public List<Integer> getNewsFeed(int userId) {

        // The feed includes the user's own tweets and followees' tweets.
        Set<Integer> sourceUserIds = new HashSet<>(
            followeesByUser.getOrDefault(
                userId, Collections.emptySet()
            )
        );

        sourceUserIds.add(userId);

        // Max-heap: newest timestamp comes first.
        PriorityQueue<FeedEntry> newestTweetsHeap =
            new PriorityQueue<>(
                (first, second) ->
                    Long.compare(
                        second.tweet.timestamp,
                        first.tweet.timestamp
                    )
            );

        // Initialize with the newest tweet from each source.
        for (int sourceUserId : sourceUserIds) {
            List<Tweet> sourceTweets =
                tweetsByUser.get(sourceUserId);

            if (sourceTweets == null || sourceTweets.isEmpty()) {
                continue;
            }

            int newestIndex = sourceTweets.size() - 1;

            newestTweetsHeap.offer(
                new FeedEntry(
                    sourceTweets.get(newestIndex),
                    sourceTweets,
                    newestIndex
                )
            );
        }

        List<Integer> newsFeed = new ArrayList<>();

        // K-way merge: extract the globally newest remaining tweet.
        while (!newestTweetsHeap.isEmpty()
                && newsFeed.size() < MAX_FEED_SIZE) {

            FeedEntry newestEntry = newestTweetsHeap.poll();

            newsFeed.add(newestEntry.tweet.tweetId);

            // Replace this source's candidate with its next older tweet.
            if (newestEntry.indexInSourceTweets > 0) {
                int olderIndex =
                    newestEntry.indexInSourceTweets - 1;

                newestTweetsHeap.offer(
                    new FeedEntry(
                        newestEntry.sourceTweets.get(olderIndex),
                        newestEntry.sourceTweets,
                        olderIndex
                    )
                );
            }
        }

        return newsFeed;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }

        followeesByUser
            .computeIfAbsent(
                followerId,
                id -> new HashSet<>()
            )
            .add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followees =
            followeesByUser.get(followerId);

        if (followees != null) {
            followees.remove(followeeId);
        }
    }
}
