# 👁‍🗨 Program flow analysis
👇👇👇👇👇 </br>
<a href="https://miro.com/welcomeonboard/c2NZanltS3V3eWVHSjJia3RPQktGblFENHRzYnVXR3pOY1pMajJmTGJueGxPdVRBUW5oUmVaTUdNUTEyVGhYY3wzNDU4NzY0NTU1MzcyNzg5OTI2fDI=?share_link_id=923203419544">Click here to go to the analysis</a> </br>
👆👆👆👆👆

# 🔎 Analysis - Comparison of Matching Algorithms

To make the comparison between complexity and precision of the score, the matching that are for text will be taken, such as TEXT and NAME.

## Library Algorithm for TEXT / NAME
The only thing that changes the matching of TEXT and NAME is the way in which they are tokenized and then do the matching using the EQUALITY type.

The EQUALITY type matching uses a repository of token repositories organized by the type of matching that is being done, the EQUALITY type is using a HashMap to store the tokens where the key is the value of the token and its value is a Set of elements that match this one. The way in which elements are being found and stored in the Set is when a new element is being added to the Set using the value of the token as a key as long as it exists or matches.

Once we have the set we are looking for with a token, the time complexity is O(1) because it is direct access, but because it is a HashMap there may be conflicts in the Bucket which in the worst case would be O(n ).

## Own algorithm implemented
### Jaro Winkler Algorithm:
To match two words we are using this algorithm that has a complexity of O(n*m), for the following operations:
- For string comparison and matching distance calculation it is O(1).
- For counting matches it has a complexity of O(n*m), where n is the length of the first word and m is the length of the second word. This is because each character of the first word is being traversed and for each one the characters of the second word are being traversed within a certain matching distance.
- For transposition counting it is O(n), where n is the length of the first word.
- For Jaro's calculation it is O(1).
- For the calculation of the common prefix it is O(p), where p is the number of characters in the common prefix, up to a maximum of 4, so it could be close to O(1).
- For the Winkler calculation it is O(1).

### Algorithm implementation
- To match the values, we are going through the values that are stored in the repository to try to find similarities, the reason for this is because not all tokens are the same and that is why the Jaro Winkler algorithm is being used, which which results in O(n).
- For the calculation of the algorithm it was explained previously.
Therefore, the complexity is O(n*m), since for each entry in the HashMap, you are performing a Jaro-Winkler comparison.

#### Advantages compared to the others.
Having this algorithm the way it was implemented helps us have a more precise score and find better matches.
- Sensitivity to variations: capable of handling variations in input data. For example, if you have two text strings that are slightly different (for example, “cat” and “kitten”), an exact equality approach would not consider them a match, while your implementation would.
- Error tolerance: It is more tolerant of input errors, such as spelling errors. This can be especially useful if you are working with data that may contain errors, such as data entered by users.
- Flexibility: Allows you to adjust the similarity threshold to determine what is considered a match. This gives you more control over the results of your algorithm.