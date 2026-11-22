class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Map<Integer, Integer> cars = new HashMap<>();
        for (int i = 0; i < position.length; i++) {
            cars.put(position[i], speed[i]);
        }

        Arrays.sort(position);

        for (int i = 0, j = position.length - 1; i < j; i++, j--) {
            int temp = position[i];
            position[i] = position[j];
            position[j] = temp;
        }

        Stack<Double> fleets = new Stack<>();

        for (int i = 0; i < position.length; i++) {
            double time = (double) (target - position[i]) / cars.get(position[i]);

            if (fleets.size() == 0) {
                fleets.push(time);
            } else if (time > fleets.peek()) {
                fleets.push(time);
            }
        }

        return fleets.size();
    }
}
