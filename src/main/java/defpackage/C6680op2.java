package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: op2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6680op2 {
    public final ArrayList a = new ArrayList();

    public static void b(ArrayList arrayList, int i, int[] iArr, int i2) {
        if (i2 >= iArr.length) {
            arrayList.add((int[]) iArr.clone());
            return;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    iArr[i2] = i3;
                    b(arrayList, i, iArr, i2 + 1);
                    break;
                } else if (i3 == iArr[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
        }
    }

    public final void a(C9076xm c9076xm) {
        this.a.add(c9076xm);
    }

    public final List c(List list) {
        if (list.isEmpty()) {
            return new ArrayList();
        }
        int size = list.size();
        ArrayList arrayList = this.a;
        if (size != arrayList.size()) {
            return null;
        }
        int size2 = arrayList.size();
        ArrayList<int[]> arrayList2 = new ArrayList();
        boolean z = false;
        b(arrayList2, size2, new int[size2], 0);
        C9076xm[] c9076xmArr = new C9076xm[list.size()];
        for (int[] iArr : arrayList2) {
            boolean z2 = true;
            for (int i = 0; i < arrayList.size(); i++) {
                if (iArr[i] < list.size()) {
                    C9076xm c9076xm = (C9076xm) arrayList.get(i);
                    C9076xm c9076xm2 = (C9076xm) list.get(iArr[i]);
                    c9076xm.getClass();
                    z2 &= c9076xm2.b.O <= c9076xm.b.O && c9076xm2.a == c9076xm.a;
                    if (!z2) {
                        break;
                    }
                    c9076xmArr[iArr[i]] = (C9076xm) arrayList.get(i);
                }
            }
            if (z2) {
                z = true;
                break;
            }
        }
        if (z) {
            return Arrays.asList(c9076xmArr);
        }
        return null;
    }
}
