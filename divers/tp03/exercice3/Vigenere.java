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
package tp03.exercice3;

import java.io.InputStream;
import java.io.OutputStream;

public class Vigenere {
    private final char[] cipherAlphabet;
    private final int lowerLimit;
    private final int upperLimit;
    private InputStream in;
    private OutputStream out;
    private String keyword;


    public Vigenere(InputStream in, OutputStream out, String keyword) {
        this.lowerLimit = 65;
        this.upperLimit = 90;
        this.cipherAlphabet = new char[upperLimit - lowerLimit + 1];

        for (int i = lowerLimit; i <= upperLimit; i++) {
            cipherAlphabet[i - lowerLimit] = (char) i;
        }

        this.in = in;
        this.out = out;
        this.keyword = keyword;
    }

    public String cipher(String text) {
        StringBuilder builder = new StringBuilder(text.length());
        int keyIndex = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            int pos = c;
            if (pos < lowerLimit || pos > upperLimit) {
                builder.append(c);
            } else {
                while (keyword.charAt(keyIndex) < lowerLimit || keyword.charAt(keyIndex) > upperLimit)
                    keyIndex++;
                char k = keyword.charAt(keyIndex);
                pos = getCharacterPosition(c);
                int pos2 = getCharacterPosition(k);
                int sum = (pos + pos2) % cipherAlphabet.length;
                builder.append(getCharacter(sum));
                keyIndex = ++keyIndex % keyword.length();
            }
        }
        return builder.toString();
    }

    public String uncipher(String text) {
        StringBuilder builder = new StringBuilder(text.length());
        int keyIndex = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            int pos = c;
            if (pos < lowerLimit || pos > upperLimit) {
                builder.append(c);
            } else {
                while (keyword.charAt(keyIndex) < lowerLimit || keyword.charAt(keyIndex) > upperLimit)
                    keyIndex++;
                char k = keyword.charAt(keyIndex);
                pos = getCharacterPosition(c);
                int pos2 = getCharacterPosition(k);
                int sum = pos - pos2;
                while (sum < 0) {
                    sum += cipherAlphabet.length;
                }
                sum = sum % cipherAlphabet.length;
                builder.append(getCharacter(sum));
                keyIndex = ++keyIndex % keyword.length();
            }
        }
        return builder.toString();
    }

    private int getCharacterPosition(char c) {
        for (int i = 0; i < cipherAlphabet.length; i++) {
            if (c == cipherAlphabet[i]) {
                return i;
            }
        }

        return -1;
    }

    private char getCharacter(int index) {
        if (index >= 0 && index < cipherAlphabet.length) {
            return cipherAlphabet[index];
        } else {
            return '?';
        }
    }

}