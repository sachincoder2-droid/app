package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class IB1 extends AbstractC8597w0 implements InterfaceC1350Mz0 {
    public final /* synthetic */ int O;
    public final BB1 P;

    public /* synthetic */ IB1(BB1 bb1, int i) {
        this.O = i;
        this.P = bb1;
    }

    @Override // defpackage.J, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.O) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!(entry instanceof Map.Entry)) {
                    return false;
                }
                Object key = entry.getKey();
                BB1 bb1 = this.P;
                Object obj2 = bb1.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && bb1.containsKey(entry.getKey());
            default:
                return this.P.containsKey(obj);
        }
    }

    @Override // defpackage.J
    public final int d() {
        switch (this.O) {
            case 0:
                BB1 bb1 = this.P;
                bb1.getClass();
                return bb1.P;
            default:
                BB1 bb2 = this.P;
                bb2.getClass();
                return bb2.P;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.O) {
            case 0:
                C6795pF2 c6795pF2 = this.P.O;
                AbstractC7063qF2[] abstractC7063qF2Arr = new AbstractC7063qF2[8];
                for (int i = 0; i < 8; i++) {
                    abstractC7063qF2Arr[i] = new C7330rF2(0);
                }
                return new JB1(c6795pF2, abstractC7063qF2Arr);
            default:
                C6795pF2 c6795pF3 = this.P.O;
                AbstractC7063qF2[] abstractC7063qF2Arr2 = new AbstractC7063qF2[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    abstractC7063qF2Arr2[i2] = new C7330rF2(1);
                }
                return new JB1(c6795pF3, abstractC7063qF2Arr2);
        }
    }
}
