Project Title: Physaroad: Physarum Polycephalum inspired simulation of road networks under disaster 
Team Members: None
Project Description (4–6 sentences): Describe the purpose and vision of your program: 
What your project is and what it does
My project utilizes the optimization properties of the slime mold Physarum Polycephalum mapped onto a real-life road network and simulates how the road network can change, including access to EMS centers, hospitals, and other important facilities, based on the placement of the disaster. The code grows a slime mold network across the roads between towns, and the user places  disaster on the map, and the network reroutes around the damage. The slime mold is essentially a road network planner, in the most optimized fashion. 
Why you selected this idea or what inspired it
I chose this idea because a research project I am currently working on studies how rural NC roads hold up during Hurricane Helene, and I want to make a tool where I can see this happen so I am better prepared for my own project while beginning to create a tool that can possibly be used by planners. 
Who the target user or audience is
The target audience is students, and later, road planners from NCDOT. 
What problem it solves or what experience it provides
This simulation allows users which towns will lose access to other parts of the area, especially access to hospitals. It also shows how much longer the trip becomes. 
How the user will interact with it (GUI or terminal)
The user will interact with it using JavaFX GUI. 
Core Requirements (specific and measurable): Create a numbered or bulleted list of everything your program will be able to do by the final submission.
The program loads a real main-road network of a county (like Mitchell County) from NC, from two CSV files exported from OpenStreetMap, and also a CSV of the county’s census block groups (population and center of population coordinates). It should draw it to scale in a JavaFX window.
The program marks the EMS center at its real coordinates, and connects it to the nearest road intersection (or node; OpenStreetMap and other GIS tools have intersections that resemble the road vectors) with an access road of the small added distance. 
When the user clicks start, the simulation will run step by step by sending flow from the hospital/EMS center to every census block group, with more populous block groups drawing more flow (because there will be more travel to-fro). Each road segment is drawn thicker or thinner based on the flow, and segments that are below a minimum thickness will fade. 
The user can click and drag to draw a disaster circle on the map. Every road segment in that circle is destroyed, and the simulation continues in real time so that the network can reroute. 
A side panel will show drive time from the hospital to each block group before and after the disaster using Dijkstra’s algorithm through JgraphT and marks any block group that is completely cut off in certain colors. 
A “stress test” button will be available to the user; this removes each road segment one at a time and ranks the 10 segments whose loss most increases the drive times to the hospital, weighted by block group population. The program will show which of these 10 segments is the same from the 10 thickest segments in the network to see the importance of those roads. 
Optional Additions / Stretch Goals: List a few ideas you might pursue if time allows.
A “show MST” button that overlays a minimum spanning tree and compares it to total road length with the Physarum network’s
The ability to simulate floods by removing roads along a line rather than just circles
The ability to export the rankings and drive times to a file
Let the user click any interaction to change the hospital location, and label it as hypothetical, and the ability to reset
User Experience Plan: Briefly describe how the user will interact with your program and what the experience will feel like.
What kind of interface will it use (GUI or terminal)?
JavaFX GUI
What will the user do when the program starts?
They will see a map of the county’s main roads, with the EMS center/Hospital highlighted
The census block group will be a dot sized by the population amount
Instructions will be above in a bar
They press start to watch the slime mold network group outward from the hospital
Different starting locations (like different counties) to choose from
They can click and drag to draw a disaster and watch the network reroute itself around the damage
The stats panel will update the drive times
They can also press “stress test” to see the most critical roads 
What will success look or feel like for the user?
The success is seeing exactly which roads and census groups were hurt the most and how much longer their trips became
How will you make the experience intuitive?
Buttons will be labeled, and there will colors that resemble certain aspects. The plan is to make red cut-off areas
There will be a legend to explain line thickness and dot size
The instructions bar will tell users what to do next
Reset button will restore the original map so that they can try a new disaster
New Concepts: List 1–2 new concepts you will research (or have researched) and integrate into your project. For each concept, include:
A short description of the concept (what it is and what it enables)
How you plan to incorporate it into your project
A list of any outside tutorials, documentation, or resources you’ll use to learn it
All resources must be approved by me

Modelling real-world systems (in this case, a slime mold flow model) 
Description: a simulation that updates a system over time. The slime mold model inspired by physarum thickens roads that carry flow and shrinks the ones that are unused. The network keeps only the most useful routes.
How I will use it: the model will grow the road network outward from the hospital and reroute after a disaster, which helps us perform calculations to rank the most important roads
Resources: (research paper)  Tero et al. (2010); Yale Scientific, "Slimy Inspiration for Effective Transportation"; Tero, Kobayashi & Nakagaki (2006)

Graph algorithms with JgraphT
Description: a java library which stores networks as graphs and runs algorithms like dijkstra’s shortest path algorithm
How I will use it: it calculates drive times from the hospital before and after a disaster, and this info is used to run a stress test that ranks the top 10 most critical roads
Resources: JgraphT homepage, JgraphT user guide, JGraphT API docs, and youtube videos on Dijkstra’s algorithm

Data sources that need to be approved:
OpenStreetMap
OSMnx
US census block group data




FEATURES: 
- Completed: loads real road and census data from CSV files
- Completed: drive times from the hospital to each area (JGraphT, Dijkstra)
- Completed: slime-mold simulation that prints the 10 most important roads
- Not completed: JavaFX map window, disaster circle, stress test comparison



Requires Java 17+ and Maven. From the project folder:

    mvn compile exec:java -Dexec.mainClass=Main

The program prints a data summary, drive times to the hospital, and the slime mold's top 10 roads.



The program prints a data summary, drive times to the hospital, and the slime mold's top 10 roads.
