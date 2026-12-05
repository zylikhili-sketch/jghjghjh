package dev.lynui;
import java.util.ArrayDeque;
public final class ClickCounter {
 private final ArrayDeque<Long> times=new ArrayDeque<>();
 public void press(long now){count(now);times.addLast(now);}
 public int count(long now){while(!times.isEmpty()&&now-times.peekFirst()>=1_000_000_000L)times.removeFirst();return times.size();}
 public void clear(){times.clear();}
}
