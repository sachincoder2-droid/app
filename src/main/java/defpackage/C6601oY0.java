package defpackage;

import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: oY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6601oY0 extends J {
    public final /* synthetic */ int O;
    public final Object P;

    public /* synthetic */ C6601oY0(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    @Override // defpackage.J, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.O) {
            case 0:
                if (obj == null ? true : obj instanceof JX0) {
                    return super.contains((JX0) obj);
                }
                return false;
            default:
                return ((BB1) this.P).containsValue(obj);
        }
    }

    @Override // defpackage.J
    public final int d() {
        switch (this.O) {
            case 0:
                return ((C6869pY0) this.P).a.groupCount() + 1;
            default:
                BB1 bb1 = (BB1) this.P;
                bb1.getClass();
                return bb1.P;
        }
    }

    public JX0 e(int i) {
        C6869pY0 c6869pY0 = (C6869pY0) this.P;
        Matcher matcher = c6869pY0.a;
        ZB0 zb0O = AbstractC9316yf3.o(matcher.start(i), matcher.end(i));
        if (zb0O.O >= 0) {
            return new JX0(c6869pY0.a.group(i), zb0O);
        }
        return null;
    }

    @Override // defpackage.J, java.util.Collection
    public boolean isEmpty() {
        switch (this.O) {
            case 0:
                return false;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.O) {
            case 0:
                return new GE2(new HE2(new C0554Fi(AbstractC6820pM.e(this), 1), new C2650Zm0(this, 21)));
            default:
                C6795pF2 c6795pF2 = ((BB1) this.P).O;
                AbstractC7063qF2[] abstractC7063qF2Arr = new AbstractC7063qF2[8];
                for (int i = 0; i < 8; i++) {
                    abstractC7063qF2Arr[i] = new C7330rF2(2);
                }
                return new JB1(c6795pF2, abstractC7063qF2Arr);
        }
    }
}
