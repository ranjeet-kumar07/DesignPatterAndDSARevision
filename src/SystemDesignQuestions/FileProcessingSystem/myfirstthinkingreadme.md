File Processing System:


Flow: Upload File
      identify File type
      process file
      post

Identify Objects:
                 File [ PDF, Word]
                 ProcessingStrategy [Compress, encrypt]
                 Observer[Logger,Notifier]
                 FileProcessor[main orchestrator]


interface File {
       void fileType(String type);
}

public class PDF implements File{
         @Override
           void fileType(String type){
                  System.out.println("PDF");
           }
}

public class WORD implements File{
@Override
void fileType(String type){
System.out.println("WORD");
}
}

interface ProcessingStrategy{
           void process();
}

public class Compress implements ProcessingStrategy{
      void process(){
            System.out.println("Compress Logic");
        }
}

public class Encrypt implements ProcessingStrategy{
void process(){
System.out.println("Encryption Logic");
}
}

interface Observer{
     void notify();
}

public class Logger implements Observer{
        void notify(){
           System.out.println("Logged logic");
       }
   }

public class Notifier implements Observer{
void notify(){
System.out.println("Notifier logic");
}
}

public class FileProcessor{
     List<Observer> observerList = new ArrayList<>;
     File file;
     ProcessingStrategy ps;
     FileProcessor(File file, ProcessingStrategy ps){
    this.file=file;
    this.ps=ps;
   }
      
     public void addObserver(Observer obs){
           observerList.add(obs);
        }
       public void removeObserver(Observer obs){
           observerList.remove(obs);
        }
     public void notifyAll(){
          
          System.out.println("file is processed");
        for(Observer obs : observerList){
            obs.notify();  
          }

}


public class Main{
      public static void main(String[] args){
      FileProcessor fp =  new FileProcessor(new PDF , new Encrypt);

      
                 