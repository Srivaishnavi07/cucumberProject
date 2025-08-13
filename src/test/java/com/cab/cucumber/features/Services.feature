@Services

Feature: cab services
Scenario Outline: Verify cab description is displayed correctly
 

Given Navigate to services page 
When click on "<Type>" service link
Then verify image and details "<Type>" "<Description>"

Examples:
|Type| Description| 

|mini| Mini Cars|
|micro| Micro Cars|
|Suv| Suv Cars|
|sedan| Sedan Cars|


