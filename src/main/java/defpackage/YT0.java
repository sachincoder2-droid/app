package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class YT0 {
    public final List a;

    public YT0(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final int a(int i) {
        int i2;
        XT0 xt0 = (XT0) AbstractC6552oM.L(i, this.a);
        if (xt0 == null || (i2 = xt0.a) == 0) {
            return 3;
        }
        return i2;
    }

    public final String b(int i) {
        int iC = AbstractC0094Ax.C(a(i));
        if (iC == 0) {
            return "Boss ki";
        }
        if (iC == 1) {
            return "tumhari";
        }
        if (iC != 2) {
            throw new C6288nN();
        }
        XT0 xt0 = (XT0) AbstractC6552oM.L(i, this.a);
        String str = xt0 != null ? xt0.b : null;
        if (str == null) {
            str = "";
        }
        return AbstractC4986iW.g(str).concat(" ki");
    }

    public final String c(int i) {
        int iC = AbstractC0094Ax.C(a(i));
        if (iC == 0) {
            return "Boss";
        }
        if (iC == 1) {
            return "tum";
        }
        if (iC != 2) {
            throw new C6288nN();
        }
        XT0 xt0 = (XT0) AbstractC6552oM.L(i, this.a);
        String str = xt0 != null ? xt0.b : null;
        if (str == null) {
            str = "";
        }
        return AbstractC4986iW.g(str);
    }
}
