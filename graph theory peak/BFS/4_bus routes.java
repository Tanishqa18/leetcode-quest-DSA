class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {

        if (source == target) {
            return 0;
        }

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < routes.length; i++) {
            for (int stop : routes[i]) {
                map.putIfAbsent(stop, new ArrayList<>());
                map.get(stop).add(i);
            }
        }

        Queue<Integer> q = new LinkedList<>();
        boolean[] visitedBus = new boolean[routes.length];
        Set<Integer> visitedStop = new HashSet<>();

        q.add(source);
        visitedStop.add(source);

        int buses = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            buses++;

            for (int i = 0; i < size; i++) {
                int stop = q.poll();

                for (int bus : map.getOrDefault(stop, new ArrayList<>())) {

                    if (visitedBus[bus]) {
                        continue;
                    }

                    visitedBus[bus] = true;

                    for (int nextStop : routes[bus]) {

                        if (nextStop == target) {
                            return buses;
                        }

                        if (!visitedStop.contains(nextStop)) {
                            visitedStop.add(nextStop);
                            q.add(nextStop);
                        }
                    }
                }
            }
        }

        return -1;
    }
}
