package defpackage;

import java.util.List;

/* JADX INFO: renamed from: t63, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7827t63 {
    public static final C2659Zo1 a;
    public static final C2659Zo1 b;
    public static final C2659Zo1 c;
    public static final C2659Zo1 d;
    public static final C2659Zo1 e;
    public static C6986pz0 f;

    static {
        int i = 7;
        a = new C2659Zo1("STATE_REG", i);
        b = new C2659Zo1("STATE_COMPLETED", i);
        c = new C2659Zo1("STATE_CANCELLED", i);
        d = new C2659Zo1("NO_RESULT", i);
        e = new C2659Zo1("PARAM_CLAUSE_0", i);
    }

    public static final void a(int i, List list) {
        int size = list.size();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException(AbstractC1329Mu.e(i, size, "Index ", " is out of bounds. The list has ", " elements."));
        }
    }

    public static final void b(List list, int i, int i2) {
        int size = list.size();
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC1329Mu.e(i, i2, "Indices are out of order. fromIndex (", ") is greater than toIndex (", ")."));
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(AbstractC1329Mu.g("fromIndex (", i, ") is less than 0."));
        }
        if (i2 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is more than than the list size (" + size + ')');
    }

    public static final boolean c(int i, int i2) {
        return i == i2;
    }
}
