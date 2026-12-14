package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class XD {
    public static final List a = AbstractC6820pM.i("👍", "😂", "😮", "😢", "😡", "❤️", "🔥", "👏", "🤔", "😎", "🙏", "🎉");
    public static final List b = AbstractC6820pM.i("good_move", "nice_try", "oops", "your_turn", "thinking", "hurry_up", "well_played", "good_game", "rematch", "thanks", "sorry", "hello");

    public static int a(String str, FW1 fw1, boolean z, boolean z2) {
        if (fw1 == null) {
            return 10;
        }
        if (fw1.b()) {
            if (fw1.c()) {
                return 11;
            }
            return b(str);
        }
        if (z2) {
            return 6;
        }
        if (z || fw1.k) {
            return b(str);
        }
        int iC = AbstractC0094Ax.C(fw1.n);
        if (iC != 0) {
            if (iC == 1) {
                return 8;
            }
            if (iC != 2) {
                if (iC == 3) {
                    return 9;
                }
                throw new C6288nN();
            }
        }
        return 7;
    }

    public static int b(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return 2;
        }
        if (string.length() > 500) {
            return 3;
        }
        for (int i = 0; i < string.length(); i++) {
            char cCharAt = string.charAt(i);
            if (cCharAt != '\n' && (Character.isISOControl(cCharAt) || cCharAt == 8232 || cCharAt == 8233)) {
                return 4;
            }
        }
        return 1;
    }
}
