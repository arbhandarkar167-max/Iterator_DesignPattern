public class IteratorDemo {
    public static void main(String[] args) {
        ChannelRepository channelRepository = new ChannelRepository();
        
        for(Iterator iter = channelRepository.getIterator(); iter.hasNext();) {
            String channel = (String)iter.next();
            System.out.println("Channel Name: " + channel);
        }
    }
    
}
