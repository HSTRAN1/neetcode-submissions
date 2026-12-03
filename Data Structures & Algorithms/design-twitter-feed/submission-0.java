class Twitter {

    private final Map<Integer, List<Tweet>> tweetsByUser;
    private final Map<Integer, Set<Integer>> followeesByUser;
    private int nextTime;

    public Twitter() {
        tweetsByUser = new HashMap<>();
        followeesByUser = new HashMap<>();
        nextTime = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        if (!tweetsByUser.containsKey(userId))
        {
            List<Tweet> tweetList = new ArrayList<>();
            tweetList.add(new Tweet(tweetId, nextTime));
            tweetsByUser.put(userId, tweetList);
        } else {
            tweetsByUser.get(userId).add(new Tweet(tweetId, nextTime));
        }
        nextTime++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        Set<Integer> authors = new HashSet<>();
        authors.add(userId);
        authors.addAll(followeesByUser.getOrDefault(userId, Collections.emptySet()));
        PriorityQueue<Tweet> maxHeap = new PriorityQueue<>(
            Comparator.comparingInt((Tweet tweet) -> tweet.time).reversed());
        
        for (int authorId : authors) {
            maxHeap.addAll(tweetsByUser.getOrDefault(authorId, Collections.emptyList()));
        }
        List<Integer> feed = new ArrayList<>();
        while (!maxHeap.isEmpty() && feed.size() < 10)
            feed.add(maxHeap.poll().id);
        
        return feed;

    }
    
    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId)
            return;
        if (!followeesByUser.containsKey(followerId)){
            Set<Integer> followeeList = new HashSet<>();
            followeeList.add(followeeId);
            followeesByUser.put(followerId, followeeList);
        } else
            followeesByUser.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (followerId == followeeId || !followeesByUser.containsKey(followerId))
            return;
        
        followeesByUser.get(followerId).remove(followeeId);
        
    }
    private class Tweet {
        private int id;
        private int time;
        public Tweet(int id, int time) {
            this.id = id;
            this.time = time;
        }
    }
}
