import java.util.*;

class Twitter {

    private int timestamp = 0;

    private Map<Integer, Tweet> tweets;

    private Map<Integer, Set<Integer>> following;

    private class Tweet {
        int tweetId;
        int time;
        Tweet next;

        Tweet(int tweetId, int time) {
            this.tweetId = tweetId;
            this.time = time;
        }
    }

    public Twitter() {
        tweets = new HashMap<>();
        following = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {

        Tweet tweet = new Tweet(tweetId, timestamp++);

        tweet.next = tweets.get(userId);

        tweets.put(userId, tweet);
    }

    public List<Integer> getNewsFeed(int userId) {

        List<Integer> feed = new ArrayList<>();

        PriorityQueue<Tweet> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.time, a.time)
        );

        if (tweets.containsKey(userId)) {
            pq.offer(tweets.get(userId));
        }

        Set<Integer> users = following.getOrDefault(
            userId, Collections.emptySet()
        );

        for (int followeeId : users) {

            if (tweets.containsKey(followeeId)) {
                pq.offer(tweets.get(followeeId));
            }
        }

        while (!pq.isEmpty() && feed.size() < 10) {

            Tweet current = pq.poll();

            feed.add(current.tweetId);

            if (current.next != null) {
                pq.offer(current.next);
            }
        }

        return feed;
    }

    public void follow(int followerId, int followeeId) {

        if (followerId == followeeId) {
            return;
        }

        following.putIfAbsent(followerId, new HashSet<>());

        following.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {

        if (followerId == followeeId) {
            return;
        }

        if (following.containsKey(followerId)) {
            following.get(followerId).remove(followeeId);
        }
    }
}
