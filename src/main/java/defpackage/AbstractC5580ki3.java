package defpackage;

import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: ki3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5580ki3 {
    public static boolean a(int i, String str) {
        char cCharAt = str.charAt(i);
        if (cCharAt != '\n' && !AbstractC5868ln2.y(".?!।", cCharAt)) {
            return false;
        }
        int i2 = i + 1;
        if (i2 >= str.length() || !Qg3.j(str.charAt(i2))) {
            return cCharAt == '\n';
        }
        if (cCharAt == '.' && i > 0) {
            int i3 = i - 1;
            if (Character.isDigit(str.charAt(i3)) || str.charAt(i3) == '.') {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static XR b(List list) {
        boolean z = false;
        C9035xd0 c9035xd0F = Z42.f(new C0554Fi(list, 1), new VR());
        C3878eN c3878eNB = B52.b(WR.Q, WR.R);
        List listO = Z42.o(c9035xd0F);
        AbstractC7891tM.t(listO, c3878eNB);
        while (true) {
            UR ur = null;
            while (true) {
                long j = 0;
                for (UR ur2 : (ArrayList) listO) {
                    String str = ur2.i;
                    switch (str.hashCode()) {
                        case -1010146767:
                            if (str.equals("opt_in")) {
                                z = false;
                                j = 0;
                                ur = ur2;
                            }
                            break;
                        case -934343034:
                            if (!str.equals("revoke")) {
                            }
                            break;
                        case -816381297:
                            if (str.equals("forced_downgrade")) {
                                if (!z) {
                                    j = ur2.e;
                                }
                                z = true;
                            }
                            break;
                        case 1485777349:
                            if (str.equals("review_cleared")) {
                            }
                            break;
                    }
                }
                return new XR(ur, z, j);
            }
        }
    }

    public static final InterfaceC3170bi1 c(InterfaceC3170bi1 interfaceC3170bi1, float f, E92 e92, boolean z, long j, long j2) {
        return (Float.compare(f, (float) 0) > 0 || z) ? interfaceC3170bi1.k(new ShadowGraphicsLayerElement(f, e92, z, j, j2)) : interfaceC3170bi1;
    }

    public static List d(int i, String str) {
        int i2;
        int i3;
        String string = AbstractC5868ln2.s0(str).toString();
        if (i <= 0 || string.length() <= i) {
            return Collections.singletonList(string);
        }
        int iMin = Math.min(i, string.length() - 1);
        int i4 = 12;
        while (true) {
            if (i4 >= iMin) {
                i2 = -1;
                break;
            }
            if (a(i4, string)) {
                i2 = i4 + 1;
                break;
            }
            i4++;
        }
        if (i2 <= 0 || i2 >= string.length()) {
            return Collections.singletonList(string);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(AbstractC5868ln2.s0(string.substring(0, i2)).toString());
        String string2 = AbstractC5868ln2.s0(string.substring(i2)).toString();
        while (string2.length() > i) {
            int iMin2 = Math.min(i, string2.length() - 1) - 1;
            while (true) {
                if (iMin2 < 12) {
                    i3 = -1;
                    break;
                }
                if (a(iMin2, string2)) {
                    i3 = iMin2 + 1;
                    break;
                }
                iMin2--;
            }
            if (i3 <= 0 || i3 >= string2.length()) {
                break;
            }
            arrayList.add(AbstractC5868ln2.s0(string2.substring(0, i3)).toString());
            string2 = AbstractC5868ln2.s0(string2.substring(i3)).toString();
        }
        if (string2.length() > 0) {
            arrayList.add(string2);
        }
        return arrayList;
    }
}
