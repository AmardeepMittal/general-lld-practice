// ****** It's better to write code in your local code editor and paste it back here *********
import java.util.concurrent.atomic.AtomicInteger;

// use helper.print("") or helper.println("") for printing logs else logs will not be visible.
public class HitCounterSolution implements Q06WebpageVisitCounterInterface {
    private Helper06 helper;
    private AtomicInteger[] pageCounts;
    int totalPageCount = 1000;
    public HitCounterSolution(){}

    public void init(int totalPages, Helper06 helper){
        this.helper=helper;
        pageCounts = new AtomicInteger[totalPages + 1];
        for(int i = 0; i <= totalPages; i++){
            pageCounts[i] = new AtomicInteger();
        }
        helper.println("hit counter initialized");
    }

    // increment visit count for pageIndex by 1
    public void incrementVisitCount(int pageIndex) {
        if(pageIndex < 0 || pageIndex > 1000 ) return;
        AtomicInteger counter = pageCounts[pageIndex];
        counter.incrementAndGet();
    }

    // return total visit count for a given page
    public int getVisitCount(int pageIndex) {
        if(pageIndex < 0 || pageIndex > 1000 ) return  -1;
        return pageCounts[pageIndex].get();
    }
}

// uncomment below code in case you are using your local ide like intellij, eclipse etc and
// comment it back again back when you are pasting completed solution in the online CodeZym editor.
// if you don't comment it back, you will get "java.lang.AssertionError: java.lang.LinkageError"
// This will help avoid unwanted compilation errors and get method autocomplete in your local code editor.

 interface Q06WebpageVisitCounterInterface {
 void init(int totalPages, Helper06 helper);
 void incrementVisitCount(int pageIndex);
 int getVisitCount(int pageIndex);
 }

 class Helper06 {
 void print(String s){System.out.print(s);}
 void println(String s){System.out.println(s);}
 }
