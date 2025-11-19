package academy.tochkavhoda.introduction;

public class ZeroSteps4
{
    
    public int min(int[][] matrix) {
        int minVal = Integer.MAX_VALUE;
        boolean found = false;
        for (int[] row : matrix) {
            for (int num : row) {
                if (num < minVal) {
                    minVal = num;
                    found = true;
                }
            }
        }
        return found ? minVal : Integer.MAX_VALUE;
    }

    
    public int max(int[][] matrix) {
        int maxVal = Integer.MIN_VALUE;
        boolean found = false;
        for (int[] row : matrix) {
            for (int num : row) {
                if (num > maxVal) {
                    maxVal = num;
                    found = true;
                }
            }
        }
        return found ? maxVal : Integer.MIN_VALUE;
    }

    
    public boolean find(int[][] matrix, int value) {
        for (int[] row : matrix) {
            for (int num : row) {
                if (num == value) {
                    return true;
                }
            }
        }
        return false;
    }

    
    public boolean isSortedDescendant(int[][] matrix) {
        for (int[] row : matrix) {
            for (int i = 0; i < row.length - 1; i++) {
                if (row[i] <= row[i + 1]) {
                    return false;
                }
            }
        }
        return true;
    }

    
    public int hasNoZeroRows(int[][] matrix) {
        int count = 0;
        for (int[] row : matrix) {
            boolean hasZero = false;
            for (int num : row) {
                if (num == 0) {
                    hasZero = true;
                    break;
                }
            }
            if (!hasZero) {
                count++;
            }
        }
        return count;
    }

    
    public boolean hasFullZeroRow(int[][] matrix) {
        for (int[] row : matrix) {
            boolean allZero = true;
            for (int num : row) {
                if (num != 0) {
                    allZero = false;
                    break;
                }
            }
            if (allZero && row.length > 0) {
                return true;
            }
        }
        return false;
    }

    
    public boolean isSymmetric(int[][] matrix) {
        int size = matrix.length;
        for (int i = 0; i < size; i++) {
            if (matrix[i].length != matrix.length) {
                
                return false;
            }
        }
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                int a = (j < matrix[i].length) ? matrix[i][j] : 0;
                int b = (i < matrix[j].length) ? matrix[j][i] : 0;
                if (a != b) {
                    return false;
                }
            }
        }
        return true;
    }

    
    public int mainDiagonalMax(int[][] matrix) {
        int maxVal = Integer.MIN_VALUE;
        int len = Math.min(matrix.length, matrix[0].length);
        for (int i = 0; i < len; i++) {
            if (matrix[i].length > i) {
                if (matrix[i][i] > maxVal) {
                    maxVal = matrix[i][i];
                }
            }
        }
        return (matrix.length == 0 || matrix[0].length == 0) ? Integer.MIN_VALUE : maxVal;
    }

    
    public int mainDiagonalPositivesSum(int[][] matrix) {
        int sum = 0;
        int len = Math.min(matrix.length, matrix[0].length);
        for (int i = 0; i < len; i++) {
            if (matrix[i].length > i && matrix[i][i] > 0) {
                sum += matrix[i][i];
            }
        }
        return sum;
    }

    
    public int secondaryDiagonalMax(int[][] matrix) {
        int maxVal = Integer.MIN_VALUE;
        int n = Math.min(matrix.length, matrix[0].length);
        for (int i = 0; i < n; i++) {
            int j = matrix[i].length - 1 - i;
            if (j >= 0 && j < matrix[i].length) {
                if (matrix[i][j] > maxVal) {
                    maxVal = matrix[i][j];
                }
            }
        }
        return (matrix.length == 0 || matrix[0].length == 0) ? Integer.MIN_VALUE : maxVal;
    }

    
    public int secondaryDiagonalPositivesSum(int[][] matrix) {
        int sum = 0;
        int n = Math.min(matrix.length, matrix[0].length);
        for (int i = 0; i < n; i++) {
            int j = matrix[i].length - 1 - i;
            if (j >= 0 && j < matrix[i].length && matrix[i][j] > 0) {
                sum += matrix[i][j];
            }
        }
        return sum;
    }

    
    public int[][] matrixSum(int[][] matrix1, int[][] matrix2) {
        int maxRows = Math.max(matrix1.length, matrix2.length);
        int[][] result = new int[maxRows][];
        for (int i = 0; i < maxRows; i++) {
            int[] row1 = i < matrix1.length ? matrix1[i] : new int[0];
            int[] row2 = i < matrix2.length ? matrix2[i] : new int[0];
            int maxLen = Math.max(row1.length, row2.length);
            result[i] = new int[maxLen];
            for (int j = 0; j < maxLen; j++) {
                int val1 = j < row1.length ? row1[j] : 0;
                int val2 = j < row2.length ? row2[j] : 0;
                result[i][j] = val1 + val2;
            }
        }
        return result;
    }

    
    public void transpose(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (j < matrix[i].length && i < matrix[j].length) {
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[j][i];
                    matrix[j][i] = temp;
                }
            }
        }
    }

    
    public void interchange(int[][] matrix) {
        int rowCount = matrix.length;
        for (int i = 0; i < rowCount; i += 2) {
            int oddIndex = i + 1;
            if (oddIndex < rowCount) {
                int[] temp = matrix[i];
                matrix[i] = matrix[oddIndex];
                matrix[oddIndex] = temp;
            }
        }
    }

    
    public int[] toLinearByRow(int[][] matrix) {
        int totalLength = 0;
        for (int[] row : matrix) {
            totalLength += row.length;
        }
        int[] result = new int[totalLength];
        int index = 0;
        for (int[] row : matrix) {
            for (int num : row) {
                result[index++] = num;
            }
        }
        return result;
    }

    
    public int[] toLinearByColumn(int[][] matrix) {
        int size = matrix.length;
        int totalLength = 0;
        for (int[] row : matrix) {
            totalLength += row.length;
        }
        int[] result = new int[totalLength];
        int index = 0;
        for (int j = 0; j < size; j++) {
            for (int i = 0; i < size; i++) {
                if (j < matrix[i].length) {
                    result[index++] = matrix[i][j];
                }
            }
        }
        return result;
    }

    
    public int[] toLinearByRowUpperTriangle(int[][] matrix) {
        int size = matrix.length;
        int count = 0;
        for (int i = 0; i < size; i++) {
            count += (matrix[i].length >= i + 1) ? (matrix[i].length - i) : 0;
        }
        int[] result = new int[count];
        int index = 0;
        for (int i = 0; i < size; i++) {
            int limit = Math.min(matrix[i].length, size);
            for (int j = i; j < limit; j++) {
                result[index++] = matrix[i][j];
            }
        }
        return result;
    }

    
    public int sumUntilNotFoundInRow(int[][] matrix, int barrier) {
        int sum = 0;
        for (int[] row : matrix) {
            for (int num : row) {
                if (num == barrier) {
                    break;
                }
                sum += num;
            }
        }
        return sum;
    }

    
    public int sumUntilNotFound(int[][] matrix, int barrier) {
        int sum = 0;
        for (int[] row : matrix) {
            for (int num : row) {
                if (num == barrier) {
                    return sum;
                }
                sum += num;
            }
        }
        return sum;
    }
}
