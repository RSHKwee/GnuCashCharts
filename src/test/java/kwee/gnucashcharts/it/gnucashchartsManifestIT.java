package kwee.gnucashcharts.it;

import kwee.testutils.it.AbstractJarManifestIT;

public class gnucashchartsManifestIT extends AbstractJarManifestIT {
  private String c_MainClass = "kwee.gnucashcharts.main.Main";
  private String c_MainClassPath = "kwee/gnucashcharts/main/Main.class";

  @Override
  protected String mainClassName() {
    return c_MainClass;
  }

  @Override
  protected String mainClassPath() {
    return c_MainClassPath;
  }
}
