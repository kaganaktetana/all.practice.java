package semester1.practice09;

public class Task_21 {

    public static class ServerNode {
        private final String ipAddress;
        private final int totalRamGb;
        private int usedRamGb;
        private boolean online;

        public ServerNode(String ipAddress, int totalRamGb,
                          int usedRamGb, boolean online) {
            this.ipAddress = ipAddress;
            this.totalRamGb = Math.max(0, totalRamGb);
            this.usedRamGb = Math.max(0,
                    Math.min(totalRamGb, usedRamGb));
            this.online = online;
        }

        public int getFreeRamGb() {
            return totalRamGb - usedRamGb;
        }

        public boolean isOnline() {
            return online;
        }

        public void deploy(int ramGb) {
            if (ramGb > 0 && getFreeRamGb() >= ramGb) {
                usedRamGb += ramGb;
            }
        }

        @Override
        public String toString() {
            return "Server: " + ipAddress +
                    ", RAM: " + usedRamGb + "/" +
                    totalRamGb + " GB, online: " + online;
        }
    }

    public static class DataCenterCluster {
        private final String clusterLocation;
        private final ServerNode[] nodes;
        private int nodeCount;

        public DataCenterCluster(String clusterLocation, int capacity) {
            this.clusterLocation = clusterLocation;
            this.nodes = new ServerNode[Math.max(0, capacity)];
            this.nodeCount = 0;
        }

        public boolean addNode(ServerNode node) {
            if (node == null || nodeCount >= nodes.length) {
                return false;
            }

            nodes[nodeCount++] = node;
            return true;
        }

        public boolean deployContainer(int requiredRamGb) {
            if (requiredRamGb <= 0) {
                return false;
            }

            for (int i = 0; i < nodeCount; i++) {
                if (nodes[i].isOnline() &&
                        nodes[i].getFreeRamGb() >= requiredRamGb) {
                    nodes[i].deploy(requiredRamGb);
                    return true;
                }
            }

            return false;
        }

        @Override
        public String toString() {
            StringBuilder result = new StringBuilder(
                    "Cluster location: " + clusterLocation + "\n"
            );

            for (int i = 0; i < nodeCount; i++) {
                result.append(nodes[i]).append("\n");
            }

            return result.toString();
        }
    }

    public static void main(String[] args) {

        DataCenterCluster cluster =
                new DataCenterCluster("Lviv Data Center", 3);

        ServerNode server1 =
                new ServerNode("192.168.1.1", 32, 10, true);

        ServerNode server2 =
                new ServerNode("192.168.1.2", 16, 8, true);

        ServerNode server3 =
                new ServerNode("192.168.1.3", 64, 20, false);

        cluster.addNode(server1);
        cluster.addNode(server2);
        cluster.addNode(server3);

        System.out.println("Initial cluster:");
        System.out.println(cluster);

        System.out.println("Deploying container with 12 GB RAM:");

        boolean result1 = cluster.deployContainer(12);
        System.out.println("Deployment successful: " + result1);

        System.out.println("\nDeploying container with 20 GB RAM:");

        boolean result2 = cluster.deployContainer(20);
        System.out.println("Deployment successful: " + result2);

        System.out.println("\nFinal cluster:");
        System.out.println(cluster);
    }
}
