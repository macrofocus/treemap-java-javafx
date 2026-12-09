# TreeMap for JavaFX (Java)

The TreeMap API in a JavaFX application written in Java: a treemap of the 2000 largest public companies, grouped by
sector and industry, sized by market value, colored by profits on a diverging palette, with the company names shrunk to
fit their cells, and a panel of settings (group by, size, color, layout algorithm, rendering) that the treemap follows.

The API calls are in `Demo.start`:

```java
AbstractTreeMap<Integer, String> treeMap = new DefaultTreeMap<>(dataFrame);
TreeMapModel<AbstractTreeMapNode<Integer, String>, Integer, String> model = treeMap.getModel();
TreeMapSettings<String> settings = model.getSettings();
settings.setGroupByColumns(Arrays.asList("Sector", "Industry"));
settings.setSizeColumn("Market Value");
settings.setColorColumn("Profits");
model.getColorMap("Profits").setPalette(PaletteFactory.Companion.getInstance().get("negpos").getPalette());
settings.getColumnSettings("Company").setLabelingResizeTextToFitShape(true);
```

The view of the treemap is a JavaFX `Node`: `treeMap.getComponent().getNativeComponent()`. The combo boxes of the panel
are bound to the settings (`getSizeColumnSelection()`, `getAlgorithmProperty()`, ...), so that they and the treemap stay
in step whichever changes them.

The data is the Forbes Global 2000 of 2021 (`Forbes Global 2000 - 2021.json`): one row per company, with its sector,
industry, continent, country, market value, revenue, profits and assets.

## Run

Requires a JDK 23 or later (JavaFX 25).

```
./gradlew run
```

## Within the Macrofocus repository

```
./gradlew :treemap-java-javafx:run
```

uses the sources of the libraries instead of their release (`localDependencies=true`).

The developer guide of the TreeMap libraries: https://www.treemap.com/documentation/libraries/
