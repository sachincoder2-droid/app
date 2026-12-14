package defpackage;

/* JADX INFO: renamed from: qi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7184qi implements InterfaceC6916pi, InterfaceC7451ri {
    public final float O;
    public final boolean P;
    public final InterfaceC0555Fi0 Q;
    public final float R;

    public C7184qi(float f, boolean z, InterfaceC0555Fi0 interfaceC0555Fi0) {
        this.O = f;
        this.P = z;
        this.Q = interfaceC0555Fi0;
        this.R = f;
    }

    @Override // defpackage.InterfaceC6916pi, defpackage.InterfaceC7451ri
    public final float b() {
        return this.R;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7184qi)) {
            return false;
        }
        C7184qi c7184qi = (C7184qi) obj;
        return K10.a(this.O, c7184qi.O) && this.P == c7184qi.P && AbstractC2894ag3.b(this.Q, c7184qi.Q);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(Float.hashCode(this.O) * 31, 31, this.P);
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.Q;
        return i + (interfaceC0555Fi0 == null ? 0 : interfaceC0555Fi0.hashCode());
    }

    @Override // defpackage.InterfaceC6916pi
    public final void j(GY gy, int i, int[] iArr, EnumC8144uI0 enumC8144uI0, int[] iArr2) {
        int i2;
        int i3;
        if (iArr.length == 0) {
            return;
        }
        int iV = gy.V(this.O);
        boolean z = this.P && enumC8144uI0 == EnumC8144uI0.P;
        Ki3 ki3 = AbstractC8255ui.a;
        if (z) {
            int length = iArr.length - 1;
            i2 = 0;
            i3 = 0;
            while (-1 < length) {
                int i4 = iArr[length];
                int iMin = Math.min(i2, i - i4);
                iArr2[length] = iMin;
                int iMin2 = Math.min(iV, (i - iMin) - i4);
                int i5 = iArr2[length] + i4 + iMin2;
                length--;
                i3 = iMin2;
                i2 = i5;
            }
        } else {
            int length2 = iArr.length;
            int i6 = 0;
            i2 = 0;
            i3 = 0;
            int i7 = 0;
            while (i6 < length2) {
                int i8 = iArr[i6];
                int iMin3 = Math.min(i2, i - i8);
                iArr2[i7] = iMin3;
                int iMin4 = Math.min(iV, (i - iMin3) - i8);
                int i9 = iArr2[i7] + i8 + iMin4;
                i6++;
                i7++;
                i3 = iMin4;
                i2 = i9;
            }
        }
        int i10 = i2 - i3;
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.Q;
        if (interfaceC0555Fi0 == null || i10 >= i) {
            return;
        }
        int iIntValue = ((Number) interfaceC0555Fi0.j(Integer.valueOf(i - i10), enumC8144uI0)).intValue();
        int length3 = iArr2.length;
        for (int i11 = 0; i11 < length3; i11++) {
            iArr2[i11] = iArr2[i11] + iIntValue;
        }
    }

    @Override // defpackage.InterfaceC7451ri
    public final void o(GY gy, int i, int[] iArr, int[] iArr2) {
        j(gy, i, iArr, EnumC8144uI0.O, iArr2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.P ? "" : "Absolute");
        sb.append("Arrangement#spacedAligned(");
        sb.append((Object) K10.b(this.O));
        sb.append(", ");
        sb.append(this.Q);
        sb.append(')');
        return sb.toString();
    }
}
