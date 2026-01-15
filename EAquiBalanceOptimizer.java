EquiBalance Horse Optimizer
The Problem
In therapeutic riding centers, manual scheduling often leads to "Horse Burnout" (overworking specific horses) or safety risks when a horse's physical capacity doesn't match the patient's needs.

My Solution (The "Genius" Part)
I developed an Optimization Engine that goes beyond simple filtering. The system calculates a Dynamic Fitness Score for each horse by balancing two conflicting factors:

Physical Capacity: Ensuring the horse can safely carry the patient's weight.

Workload Sustainability: Subtracting points based on how many sessions the horse has already performed this week to ensure animal welfare.

Technical Implementation
Java Streams API: Used for high-performance data filtering and selection.

Heuristic Algorithm: Implemented a custom scoring formula to automate complex decision-making.

Robustness: Includes Exception Handling to manage cases where no optimal match is found without crashing the system.

