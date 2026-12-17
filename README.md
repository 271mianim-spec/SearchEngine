# Mini Search Engine - Semester Project

**Student(s):** Matthew M.
**Partner contributions:** Individual Project

## Project overview
This project uses an inverted index (Maps because of how they can store data under String keys 
rather than integer indexes. Using this, we can associate a unique word's matching documents by 
storing the matching documents under the unique word itself, which functions as the key. This method is much 
more efficient because fetching the data under a key is (with good hashing and ideal circumstances),
O(1). The list of documents connected to each key are stored in a Set, which is the most ideal
since it doesn't allow duplicate entries. For example, if a document has two of the same word, the
Set would not put the same document in the list twice.

[Briefly explain the inverted index and why you used Map + Set.]

## Running the program
From the folder containing the .java files:

It's important to note that this program makes use of ANSI colors, which might not in all terminals
support them!

```sh
javac *.java
java SearchMain
```

Optional document folder: `java SearchMain path/to/folder` (expects `.txt` files).

## Core functionality
When the program is run, it starts by indexing each document for every unique word using TextTokenizer, 
making sure every indexed word is a valid length, lowercase, and is separated via punctuation/spaces. For every new 
unique word, the system adds the word to a Map and creates a Set containing the document's filename. For
duplicate keys (duplicate unique words) under a different filename, the indexing method will add the
filename to the key's related Set. This would not work under the same filename since Sets do not 
allow for duplicate entries. 

When the user requests a single word lookup, assuming he provided user input is valid, the program will
input it into TextTokenizer
take the user query and put it into the map as a key, which will return the data connected to the key.
If the word was indexed and stored by the indexing method, it will return those results. Otherwise, it
will return an empty tree since no results are found. A user's query must contain 1 unique word with atleast
2 characters.

The OR/ANY search method uses a modified version of the single word lookup method and checks
each unique word in the user's query. The system will combine the results of each single word lookup into
one set.
 
The AND/ALL search method, similarly to OR/ANY searches, uses a modified version of the single word lookup
method and checks each unique word in the user's query. The AND/ALL method however first checks the first 
unique word in the user's query. Assuming in this example that each word has matches, the first word's 
results are stored in a unique Set (called results). Afterward, each unique word in the user's query is 
checked to make sure each word's results exists in the global results Set. If there is a result that
is in one set but not the other, the result is removed from the global results Set.

The remove method, assuming the user inputs a valid filename, will first start by retrieving the document's 
text from a map called documentWords (which was set during the document's indexing). The document's text is 
found by using the filename as the key. Each unique word in the document's text is looked up in the index, and (assuming
it exists in the index) has the filename removed from the associated Set. If the set is empty, the word is stored 
in a new Set called wordsToRemove. After the remove method finishes processing the document, the method will 
iterate through the wordsToRemove set and remove each word from the index entirely, since they are empty and no longer needed.
Finally, the filename is removed from the documentWords map.
[Describe indexing, single-word lookup, ALL/AND, ANY/OR, and removal.]

## Extension (required)
The extension I decided to add to the project was the ability to read the contents of 
one of the returned matches for your search result. This heavily improves the functionality
of the program by providing everything the user needs within the program itself, instead of
expecting the user to open the file externally. Additionally, the program highlights the search
term in red and surrounds each word by stars (*). This makes it clear to the user where the match
was found.

## Testing
**Single Word Search**
_"security"_ and _"SECURITY!"_ -> return the same results

**ALL/AND Search**
Searched "algorithms graph" -> returned 2 matches
(04_robotics_club.txt)
(10_game_design.txt)
Searched "graph qwerty" -> no results (graph as results, but qwerty does not)

**OR/ANY Search**
Searched "robot java" -> returned 2 matches
(01_java_collections.txt) has the word "java"
(04_robotics_club.txt) has the word "robot"
Searched 'robot robot java' -> returned 2 matches, same as before

**Empty Doc**
11_empty.txt has the following text: "A! I?"
Single Word Search yields no results from A, A!, I, or I?, because TextTokenizer blocked
these words from being indexed

**Doc Removal**
Searched "robot" -> returned 04_robotics_club.txt
Index stats -> 11 documents and 225 words
Removed document 04_robotics_club.txt
Searched "robot" after the removal -> no matches
Index stats -> 10 documents and 200 words

**Doc Replacement**
IndexingTester.java tests document replacement. It indexes an initial file, and makes sure
the initial words are found by search. If that passes (which it does), it will then reindex
the document with the words changed. When searching for the initial words, the search yields
no results but the new words get results. All of these checks pass in the file. 

[List specific tests and actual results, including no matches, punctuation/case,
missing terms, empty documents, replacing a document, and document removal.]

## Sources
[List every permitted outside resource with enough information to locate it.]
https://www.codecademy.com/resources/docs/java/strings/split
https://www.geeksforgeeks.org/java/java-collection-removeif-method/
https://www.geeksforgeeks.org/dsa/removing-punctuations-given-string/
https://www.geeksforgeeks.org/java/set-addall-method-in-java-with-examples/
https://stackoverflow.com/questions/50306020/how-do-i-replace-a-string-while-maintaining-the-case
https://www.geeksforgeeks.org/java/how-to-print-colored-text-in-java-console/
