package defpackage;

/* JADX INFO: renamed from: ur, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8292ur {
    public static final C1102Kp a = new C1102Kp(-1.0f);
    public static final C1102Kp b = new C1102Kp(1.0f);
    public static final C0998Jp c = new C0998Jp(-1.0f);
    public static final C0998Jp d = new C0998Jp(1.0f);

    public static String a(XS xs) {
        StringBuilder sb = new StringBuilder();
        int iOrdinal = xs.c.ordinal();
        String str = xs.g;
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal == 4 || iOrdinal == 5) {
                    String str2 = xs.e;
                    if (!AbstractC8011tn2.o(str2)) {
                        sb.append(AbstractC5868ln2.s0(str2).toString());
                        sb.append("\n\n");
                    }
                    sb.append(AbstractC5868ln2.s0(xs.j).toString());
                    sb.append("\n\n");
                } else {
                    sb.append(AbstractC5868ln2.s0(str).toString());
                    sb.append("\n\n");
                }
            } else if (!AbstractC8011tn2.o(str)) {
                sb.append(AbstractC5868ln2.s0(str).toString());
                sb.append("\n\n");
            } else {
                int i = 0;
                for (Object obj : xs.k) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    C9568zc2 c9568zc2 = (C9568zc2) obj;
                    sb.append(i2);
                    sb.append(". ");
                    sb.append(AbstractC5868ln2.s0(c9568zc2.a).toString());
                    String str3 = c9568zc2.b;
                    if (!AbstractC8011tn2.o(str3)) {
                        sb.append(" — ");
                        sb.append(AbstractC5868ln2.s0(str3).toString());
                    }
                    sb.append('\n');
                    i = i2;
                }
            }
        } else if (!AbstractC8011tn2.o(str)) {
            sb.append(AbstractC5868ln2.s0(str).toString());
            sb.append("\n\n");
        } else {
            sb.append(AbstractC5868ln2.s0(xs.f).toString());
            sb.append("\n\n");
        }
        String str4 = xs.i;
        if ((!AbstractC8011tn2.o(str4)) && !AbstractC5868ln2.x(sb, AbstractC5868ln2.s0(str4).toString(), false)) {
            sb.append(AbstractC5868ln2.s0(str4).toString());
            sb.append("\n\n");
        }
        if (!xs.h.isEmpty()) {
            sb.append(AbstractC6552oM.Q(xs.h, " ", null, null, null, 62));
        }
        return AbstractC6494o8.l(sb);
    }

    public static boolean b() {
        return C8560vr.d;
    }
}
