package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: xV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8999xV {
    public final List a;

    public C8999xV(ArrayList arrayList, float[] fArr) {
        this.a = arrayList;
    }

    public void a(int i) {
        List list = this.a;
        if ((!list.isEmpty()) && (((Number) list.get(0)).intValue() == i || ((Number) list.get(list.size() - 1)).intValue() == i)) {
            return;
        }
        int size = list.size();
        list.add(Integer.valueOf(i));
        while (size > 0) {
            int i2 = ((size + 1) >>> 1) - 1;
            int iIntValue = ((Number) list.get(i2)).intValue();
            if (i <= iIntValue) {
                break;
            }
            list.set(size, Integer.valueOf(iIntValue));
            size = i2;
        }
        list.set(size, Integer.valueOf(i));
    }

    public int b() {
        int iIntValue;
        List list = this.a;
        if (!(list.size() > 0)) {
            AbstractC5255jW2.c("Set is empty");
            throw null;
        }
        int iIntValue2 = ((Number) list.get(0)).intValue();
        while ((!list.isEmpty()) && ((Number) list.get(0)).intValue() == iIntValue2) {
            list.set(0, AbstractC6552oM.R(list));
            list.remove(list.size() - 1);
            int size = list.size();
            int size2 = list.size() >>> 1;
            int i = 0;
            while (i < size2) {
                int iIntValue3 = ((Number) list.get(i)).intValue();
                int i2 = (i + 1) * 2;
                int i3 = i2 - 1;
                int iIntValue4 = ((Number) list.get(i3)).intValue();
                if (i2 < size && (iIntValue = ((Number) list.get(i2)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    list.set(i, Integer.valueOf(iIntValue));
                    list.set(i2, Integer.valueOf(iIntValue3));
                    i = i2;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    list.set(i, Integer.valueOf(iIntValue4));
                    list.set(i3, Integer.valueOf(iIntValue3));
                    i = i3;
                }
            }
        }
        return iIntValue2;
    }

    public C8999xV() {
        this.a = new ArrayList();
    }
}
