package Multiple_Interface;

public interface Multiple_Interface {
    interface Camera{
        void camera();
    }
    interface MusicPlayer{
        void musicPlayer();
    }
}
 class Smartphone implements Multiple_Interface{
    void camera(){
        System.out.println("Uses camera");
    }
    void musicplayer(){
        System.out.println("Uses MusicPlayer");
    }
 }
