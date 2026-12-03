"""
Physaroad data prep (run once, outside the Java program).
Downloads a county's main roads from OpenStreetMap with OSMnx and the county's
census block groups from the U.S. Census Bureau, then saves three CSV files
that the Java program reads.

Road data (c) OpenStreetMap contributors.
"""
import osmnx as ox
import pandas as pd

PLACE = "Mitchell County, North Carolina, USA"
STATE_FIPS = "37"     # North Carolina
COUNTY_FIPS = "121"   # Mitchell County

# Only the main roads, so the map stays a manageable size.
# Remove "tertiary" if the network is too big; add it back if it is too sparse.
MAIN_ROADS = '["highway"~"motorway|trunk|primary|secondary|tertiary"]'

# ---- 1. Roads ----
G = ox.graph.graph_from_place(PLACE, network_type="drive", custom_filter=MAIN_ROADS)
G = ox.routing.add_edge_speeds(G)        # estimated speed for each road
G = ox.routing.add_edge_travel_times(G)  # seconds to drive each segment
G = ox.convert.to_undirected(G)          # roads go both ways

nodes, edges = ox.convert.graph_to_gdfs(G)
print(len(nodes), "intersections,", len(edges), "road segments")

nodes = nodes.reset_index()[["osmid", "y", "x"]]
nodes.columns = ["id", "lat", "lon"]
nodes.to_csv("intersections.csv", index=False)

edges = edges.reset_index()[["u", "v", "length", "travel_time"]]
edges.columns = ["from", "to", "length_m", "time_s"]
edges.to_csv("roads.csv", index=False)

# ---- 2. Census block groups (population + center of population) ----
URL = "https://www2.census.gov/geo/docs/reference/cenpop2020/blkgrp/CenPop2020_Mean_BG.txt"
bg = pd.read_csv(URL, dtype=str, encoding="utf-8-sig")
bg = bg[(bg["STATEFP"] == STATE_FIPS) & (bg["COUNTYFP"] == COUNTY_FIPS)]
bg["id"] = bg["TRACTCE"] + "-" + bg["BLKGRPCE"]
bg = bg[["id", "POPULATION", "LATITUDE", "LONGITUDE"]]
bg.columns = ["id", "population", "lat", "lon"]
bg.to_csv("blockgroups.csv", index=False)
print(len(bg), "block groups")
