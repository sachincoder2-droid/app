package defpackage;

import com.getmaya.android.R;
import java.util.Map;

/* JADX INFO: renamed from: kM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5481kM0 {
    public static final Map a = PU0.g(new C5911ly1("board.1", Integer.valueOf(R.string.toolsui_chess_step_board_1)), new C5911ly1("board.2", Integer.valueOf(R.string.toolsui_chess_step_board_2)), new C5911ly1("pawn.1", Integer.valueOf(R.string.toolsui_chess_step_pawn_1)), new C5911ly1("pawn.2", Integer.valueOf(R.string.toolsui_chess_step_pawn_2)), new C5911ly1("rook.1", Integer.valueOf(R.string.toolsui_chess_step_rook_1)), new C5911ly1("rook.2", Integer.valueOf(R.string.toolsui_chess_step_rook_2)), new C5911ly1("bishop.1", Integer.valueOf(R.string.toolsui_chess_step_bishop_1)), new C5911ly1("knight.1", Integer.valueOf(R.string.toolsui_chess_step_knight_1)), new C5911ly1("knight.2", Integer.valueOf(R.string.toolsui_chess_step_knight_2)), new C5911ly1("queen.1", Integer.valueOf(R.string.toolsui_chess_step_queen_1)), new C5911ly1("king.1", Integer.valueOf(R.string.toolsui_chess_step_king_1)), new C5911ly1("capture.1", Integer.valueOf(R.string.toolsui_chess_step_capture_1)), new C5911ly1("check.1", Integer.valueOf(R.string.toolsui_chess_step_check_1)), new C5911ly1("check.2", Integer.valueOf(R.string.toolsui_chess_step_check_2)), new C5911ly1("check.3", Integer.valueOf(R.string.toolsui_chess_step_check_3)), new C5911ly1("special.1", Integer.valueOf(R.string.toolsui_chess_step_special_1)), new C5911ly1("special.2", Integer.valueOf(R.string.toolsui_chess_step_special_2)), new C5911ly1("special.3", Integer.valueOf(R.string.toolsui_chess_step_special_3)), new C5911ly1("values.1", Integer.valueOf(R.string.toolsui_chess_step_values_1)), new C5911ly1("opening.1", Integer.valueOf(R.string.toolsui_chess_step_opening_1)), new C5911ly1("opening.2", Integer.valueOf(R.string.toolsui_chess_step_opening_2)), new C5911ly1("opening.3", Integer.valueOf(R.string.toolsui_chess_step_opening_3)), new C5911ly1("tactics.1", Integer.valueOf(R.string.toolsui_chess_step_tactics_1)), new C5911ly1("tactics.2", Integer.valueOf(R.string.toolsui_chess_step_tactics_2)), new C5911ly1("tactics.3", Integer.valueOf(R.string.toolsui_chess_step_tactics_3)), new C5911ly1("mates.1", Integer.valueOf(R.string.toolsui_chess_step_mates_1)), new C5911ly1("mates.2", Integer.valueOf(R.string.toolsui_chess_step_mates_2)), new C5911ly1("mates.3", Integer.valueOf(R.string.toolsui_chess_step_mates_3)));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:58:0x00c7 A[RETURN, SYNTHETIC] */
    public static int a(String str) {
        switch (str) {
            case "special":
                return R.string.toolsui_chess_lesson_special;
            case "tactics":
                return R.string.toolsui_chess_lesson_tactics;
            case "bishop":
                return R.string.toolsui_chess_lesson_bishop;
            case "opening":
                return R.string.toolsui_chess_lesson_opening;
            case "knight":
                return R.string.toolsui_chess_lesson_knight;
            case "values":
                return R.string.toolsui_chess_lesson_values;
            case "king":
                return R.string.toolsui_chess_lesson_king;
            case "pawn":
                return R.string.toolsui_chess_lesson_pawn;
            case "rook":
                return R.string.toolsui_chess_lesson_rook;
            case "board":
                return R.string.toolsui_chess_lesson_board;
            case "check":
                return R.string.toolsui_chess_lesson_check;
            case "mates":
                return R.string.toolsui_chess_lesson_mates;
            case "queen":
                return R.string.toolsui_chess_lesson_queen;
            case "capture":
                return R.string.toolsui_chess_lesson_capture;
            default:
                return R.string.toolsui_chess_learn_title;
        }
    }
}
