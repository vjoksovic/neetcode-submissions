class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        cols = defaultdict(set)
        rows = defaultdict(set)
        squares = defaultdict(set)

        for r in range(9):
            for c in range(9):
                if board[r][c] == ".":
                    continue
                if board[r][c] in rows[r]:
                    return False
                else:
                    rows[r].add(board[r][c])
                if board[r][c] in cols[c]:
                    return False
                else:
                    cols[c].add(board[r][c])
                if board[r][c] in squares[c//3*3+r//3]:
                    return False
                else:
                    squares[c//3*3+r//3].add(board[r][c])

        return True