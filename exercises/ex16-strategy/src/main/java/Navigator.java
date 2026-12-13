public class Navigator {

  private DirectionGenerator generator;

  public Navigator(DirectionGenerator generator) {
    this.generator = generator;
  }

  public void setDirectionGenerator(DirectionGenerator generator) {
    this.generator = generator;
  }

  public String getDirections(String destination) {
    return generator.getDirections(destination);
  }
}