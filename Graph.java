package semproject;

import java.util.*;

class Graph {

    static class Edge {
        String src, dest;
        int wt;
        Edge(String s, String d, int w) {
            src = s;
            dest = d;
            wt = w;
        }
    }

    private HashMap<String, ArrayList<Edge>> graph;
    private ArrayList<String> cities;

    public Graph() {
        graph = new HashMap<>();
        cities = new ArrayList<>();
    }


    public void addCity(String city) {
        if (!graph.containsKey(city)) {
            graph.put(city, new ArrayList<>());
            cities.add(city);
        }
    }


    public void addEdge(String src, String dest, int wt) {
        graph.get(src).add(new Edge(src, dest, wt));
        graph.get(dest).add(new Edge(dest, src, wt));
    }


    public HashMap<String, Integer> dijkstra(String src) {
        //created pair of name with distance
        HashMap<String, Integer> dist = new HashMap<>();
        for (String city : cities) {
            dist.put(city, Integer.MAX_VALUE);
        }
        dist.put(src, 0);

        PriorityQueue<Edge> pq = new PriorityQueue<>((a, b) -> a.wt - b.wt);
        pq.add(new Edge(src, src, 0));

        while (!pq.isEmpty()) {
            Edge curr = pq.poll();
            String u = curr.src;


            for (Edge e : graph.get(u)) {
                String v = e.dest;

                if (dist.get(u) + e.wt < dist.get(v)) {
                    dist.put(v, dist.get(u) + e.wt);
                    pq.add(new Edge(v, v, dist.get(v)));
                }
            }
        }
        return dist;
    }

    public void displayShortestPaths(HashMap<String, Integer> dist) {
        for (String city : dist.keySet()) {
            System.out.println("Shortest distance from source to " + city + ": " + dist.get(city) + " km");
        }
    }


    public int getShortestDistance(String src, String dest) {
        HashMap<String, Integer> dist = dijkstra(src);
        return dist.get(dest);
    }

    public void createGraph() {
        String[] cityNames = {"Karachi", "Lahore", "Islamabad", "Rawalpindi", "Peshawar", "Quetta"};

        for (String city : cityNames) {
            addCity(city);
        }

        // Adding edges with distances (these are just sample distances)
        addEdge("Karachi", "Lahore", 1200);
        addEdge("Karachi", "Islamabad", 1400);
        addEdge("Lahore", "Islamabad", 270);
        addEdge("Lahore", "Rawalpindi", 20);
        addEdge("Islamabad", "Rawalpindi", 15);
        addEdge("Rawalpindi", "Peshawar", 180);
        addEdge("Quetta", "Peshawar", 300);
    }

}
//intialize array of visites and dest
//take shortest distance that is unvisited
//e.src+wt<e.dest:relaxation

