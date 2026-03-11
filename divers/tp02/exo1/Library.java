/*
 * Java programming laboratory work.
 *
 * Copyright (C) 2002-2020 Alain Lebret
 * ENSICAEN
 * 6 Bd Maréchal Juin
 * 14000 Caen, France
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
 *  or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package tp02.exo1;

import java.util.ArrayList;
import java.util.List;

/**
 * A library that contains various types of documents (documents, books, etc.).
 */
public class Library {
    /**
     * The maximum number of documents in the library.
     */
    private final int capacity;

    /**
     * The current number of documents in the library.
     */
    private int nbDocuments;

    /**
     * The documents of the library.
     */
    private final Document[] documents;

    /**
     * Creates a new library with a given capacity.
     *
     * @param capacity The capacity of the library.
     */
    public Library(int capacity) {
        this.capacity = capacity;
        nbDocuments = 0;
        documents = new Document[capacity];
    }

    /**
     * Returns the capacity of the library.
     *
     * @return The capacity of the library.
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Returns the current number of documents in the library.
     *
     * @return The number of documents in the library.
     */
    public int getNbDocuments() {
        return nbDocuments;
    }

    /**
     * Returns the document at the given index in the library.
     *
     * @param index The index of the document.
     * @return The document at the given index in the library.
     */
    public Document getDocument(int index) {
        return documents[index];
    }

    /**
     * Adds a given document to the library.
     *
     * @param document The document to add.
     * @throws DocumentException Exception thrown when the capacity is exceeded.
     */
    public void addDocument(Document document) throws DocumentException {
        if (nbDocuments < capacity) {
            documents[nbDocuments] = document;
            nbDocuments++;
        } else {
            throw new DocumentException("Unable to add a document in the library.");
        }
    }

    /**
     * Searches for all documents in the library whose title contains the
     * given keyword.
     *
     * @param keyword The keyword to search for in the titles.
     * @return An array of documents whose title contains the keyword.
     */
    public Document[] searchByTitle(String keyword) {
        List<Document> matchingDocuments = new ArrayList<>();
        for (Document document : documents) {
            if (document.getTitle().equalsIgnoreCase(keyword)) {
                matchingDocuments.add(document);
            }
        }
        return matchingDocuments.toArray(new Document[0]);
    }

    /**
     * Searches for all books in the library whose author's name contains the
     * given keyword.
     *
     * @param keyword The keyword to search for in the authors' names.
     * @return An array of books whose author's name contains the keyword.
     */
    public Document[] searchByAuthor(String keyword) {
        List<Document> foundDocuments = new ArrayList<>();
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i] instanceof Book) {
                Book book = (Book) documents[i];
                if (book.getAuthor().equals(keyword)) {
                    foundDocuments.add(book);
                }
            }
        }
        return foundDocuments.toArray(new Document[foundDocuments.size()]);
    }

    /**
     * Removes the document with the given number from the library.
     *
     * @param number The number of the document to remove.
     * @throws DocumentException Exception thrown when the document is not found.
     */
    public void removeDocument(int number) throws DocumentException {
        int indexToRemove = -1;
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i].getNumber() == number) {
                indexToRemove = i;
                break;
            }
        }
        if (indexToRemove == -1) {
            throw new DocumentException("Document not found in the library.");
        }
        for (int i = indexToRemove; i < nbDocuments - 1; i++) {
            documents[i] = documents[i + 1];
        }
        nbDocuments--;
    }

    @Override
    public String toString() {
        StringBuilder content = new StringBuilder();

        for (Document aDocument : documents) {
            content.append(aDocument);
            content.append("\n");
        }
        return content.toString();
    }

}
