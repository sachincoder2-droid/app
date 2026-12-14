package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: m70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5954m70 extends AbstractC3776e0 implements InterfaceC5686l70, Serializable {
    public final Enum[] O;

    public C5954m70(Enum[] enumArr) {
        this.O = enumArr;
    }

    @Override // defpackage.J, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r4 = (Enum) obj;
        return ((Enum) AbstractC0450Ei.B(this.O, r4.ordinal())) == r4;
    }

    @Override // defpackage.J
    public final int d() {
        return this.O.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.O;
        int length = enumArr.length;
        if (i < 0 || i >= length) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, length, "index: ", ", size: "));
        }
        return enumArr[i];
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r4 = (Enum) obj;
        int iOrdinal = r4.ordinal();
        if (((Enum) AbstractC0450Ei.B(this.O, iOrdinal)) == r4) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return indexOf((Enum) obj);
        }
        return -1;
    }
}
