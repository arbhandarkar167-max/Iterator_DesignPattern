public class ChannelRepository implements Container {
    public String Channels[] = {"Sony", "Sab", "Start Plus", "Disney", "Zee"};
    
    @Override
    public Iterator getIterator() {
        return new ChannelIterator();
    }

    private class ChannelIterator implements Iterator {
        int index;

        @Override
        public boolean hasNext() {
          if(index < Channels.length) {
              return true;
          }          return false;
    }

        @Override
        public Object next() {
            if(this.hasNext()) {
            
           String channel = Channels[index];
           index += 2;  

            return channel;
            }
            return null;
        }
    }
    
}