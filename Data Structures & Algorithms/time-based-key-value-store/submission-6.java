class TimeMap {

        private Map<String, List<Map.Entry<Integer, String>>> map;

        public TimeMap() {
            map = new HashMap<>();
        }

        public void set(String key, String value, int timestamp) {
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(new AbstractMap.SimpleEntry<>(timestamp, value));
        }

         public String get(String key, int timestamp) {
            if (!map.containsKey(key)) {
                return "";
            }
            String res = "";
            int r = map.get(key).size()-1;
            int l = 0;
            while (l <= r) {
                int m = (l + r) / 2;
                if (map.get(key).get(m).getKey() == timestamp) {
                    return map.get(key).get(m).getValue();
                }
                if (map.get(key).get(m).getKey() <= timestamp) {
                    res = map.get(key).get(m).getValue();
                    l = m + 1;
                } else 
                    r = m - 1;
            }
            return  res;
        }
    }
