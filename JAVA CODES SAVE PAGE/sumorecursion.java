public class sumorecursion {
  static int p = 0;

  static void sumo2(int count)

  {
    if (count == 0) {
      return;
    }

    sumo2(count - 1);
    System.out.println(p = p + count);
    // sumo2(count-1);
  }

  public static void main(String[] args) {
    sumorecursion.sumo2(5);    
  }}
