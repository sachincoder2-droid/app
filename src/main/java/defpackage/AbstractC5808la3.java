package defpackage;

import android.graphics.Paint;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: la3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5808la3 {
    public static final C0734Hb a() {
        return new C0734Hb(new Paint(7));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    public static C1547Ow1 b(String str, ArrayList arrayList) {
        Object next;
        boolean z;
        String str2;
        EnumC2866ab0 enumC2866ab0;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                N90 n90 = ((P90) next).a;
                float f = n90.d * n90.e;
                do {
                    Object next2 = it.next();
                    N90 n91 = ((P90) next2).a;
                    float f2 = n91.d * n91.e;
                    if (Float.compare(f, f2) < 0) {
                        next = next2;
                        f = f2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        P90 p90 = (P90) next;
        if (p90 == null) {
            return new C1547Ow1(0, null, false, 0.0f, "");
        }
        EnumC2866ab0 enumC2866ab1 = EnumC2866ab0.O;
        C3401cb0 c3401cb0 = p90.b;
        if (str == null) {
            z = false;
        } else {
            C3134bb0 c3134bb0 = c3401cb0.b;
            if (AbstractC2894ag3.b(c3134bb0 != null ? c3134bb0.a : null, str) && ((enumC2866ab0 = c3401cb0.a) == enumC2866ab1 || enumC2866ab0 == EnumC2866ab0.P)) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean z2 = z;
        if (c3401cb0.a != enumC2866ab1) {
            str2 = "";
        } else {
            C3134bb0 c3134bb1 = c3401cb0.b;
            String str3 = c3134bb1 != null ? c3134bb1.b : null;
            if (str3 == null) {
                str2 = "";
            } else {
                str2 = str3;
            }
        }
        int size = arrayList.size();
        int i = W90.j;
        return new C1547Ow1(size, c3401cb0.a, z2, AbstractC9172y73.c(p90.a).a, str2);
    }

    public static String c(String str) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(AbstractC5868ln2.s0(str).toString().getBytes(SD.a));
        StringBuilder sb = new StringBuilder("k:");
        for (int i = 0; i < 4; i++) {
            byte b = bArrDigest[i];
            char[] cArr = C1390Nj0.f;
            sb.append(cArr[(b & 255) >>> 4]);
            sb.append(cArr[b & 15]);
        }
        return sb.toString();
    }
}
