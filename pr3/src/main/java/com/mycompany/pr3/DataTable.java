package com.mycompany.pr3;

import java.util.Hashtable;

public class DataTable implements Featurable {
    private String[][] data;
    private int rows;
    private int cols;
    private String foreground;
    private String background;
    private String font;

    public DataTable(int rows, int cols) throws TableException {
        if (rows > 200 || cols > 200) {
            throw new TableException("Rows and columns cannot exceed 200");
        }
        this.rows = rows;
        this.cols = cols;
        this.data = new String[rows][cols];
        this.foreground = "Black";
        this.background = "White";
        this.font = "Arial";
    }

    public void insertValue(int row, int col, String value) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            data[row][col] = value;
        }
    }

    public String getValue(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            return data[row][col];
        }
        return null;
    }

    public void insertRow(int position) throws TableException {
        if (rows + 1 > 200) {
            throw new TableException("Cannot insert row. Total rows would exceed 200");
        }
        String[][] newData = new String[rows + 1][cols];
        for (int i = 0; i < position; i++) {
            System.arraycopy(data[i], 0, newData[i], 0, cols);
        }
        for (int i = position; i < rows; i++) {
            System.arraycopy(data[i], 0, newData[i + 1], 0, cols);
        }
        data = newData;
        rows++;
    }

    public void insertColumn(int position) throws TableException {
        if (cols + 1 > 200) {
            throw new TableException("Cannot insert column. Total columns would exceed 200");
        }
        String[][] newData = new String[rows][cols + 1];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < position; j++) {
                newData[i][j] = data[i][j];
            }
            for (int j = position; j < cols; j++) {
                newData[i][j + 1] = data[i][j];
            }
        }
        data = newData;
        cols++;
    }

    public void deleteRow(int position) {
        if (rows <= 1) return;
        String[][] newData = new String[rows - 1][cols];
        for (int i = 0; i < position; i++) {
            System.arraycopy(data[i], 0, newData[i], 0, cols);
        }
        for (int i = position + 1; i < rows; i++) {
            System.arraycopy(data[i], 0, newData[i - 1], 0, cols);
        }
        data = newData;
        rows--;
    }

    public void deleteColumn(int position) {
        if (cols <= 1) return;
        String[][] newData = new String[rows][cols - 1];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < position; j++) {
                newData[i][j] = data[i][j];
            }
            for (int j = position + 1; j < cols; j++) {
                newData[i][j - 1] = data[i][j];
            }
        }
        data = newData;
        cols--;
    }

    public void populateFromHashtable(Hashtable<String, String> hashtable) {
        int row = 0, col = 0;
        for (String key : hashtable.keySet()) {
            if (row >= rows) break;
            if (col < cols) data[row][col++] = key;
            if (col < cols) data[row][col++] = hashtable.get(key);
            if (col >= cols) {
                col = 0;
                row++;
            }
        }
    }

    public void display() {
        System.out.println("\nTable (" + rows + "x" + cols + ") [FG:" + foreground + ", BG:" + background + ", Font:" + font + "]");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print((data[i][j] == null ? "null" : data[i][j]) + "\t");
            }
            System.out.println();
        }
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }

    @Override
    public void setForeground(String color) { this.foreground = color; }

    @Override
    public String getForeground() { return foreground; }

    @Override
    public void setBackground(String color) { this.background = color; }

    @Override
    public String getBackground() { return background; }

    @Override
    public void setFont(String font) { this.font = font; }

    @Override
    public String getFont() { return font; }
}
