package com.alenga;

/**
 * PathIsFileException
 */
public class PathIsFileException extends Exception {
    public PathIsFileException() {
        super("The specified Path is a file.");
    }
}
