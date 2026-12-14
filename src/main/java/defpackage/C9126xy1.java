package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: xy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9126xy1 extends AbstractC4526gm2 implements Parcelable, InterfaceC1276Mg2 {
    public static final Parcelable.Creator<C9126xy1> CREATOR = new C8858wy1(0);
    public final InterfaceC1484Og2 P;
    public C1380Ng2 Q;

    public C9126xy1(Object obj, InterfaceC1484Og2 interfaceC1484Og2) {
        this.P = interfaceC1484Og2;
        C1380Ng2 c1380Ng2 = new C1380Ng2(obj);
        if (AbstractC0757Hg2.a.i() != null) {
            C1380Ng2 c1380Ng3 = new C1380Ng2(obj);
            c1380Ng3.a = 1;
            c1380Ng2.b = c1380Ng3;
        }
        this.Q = c1380Ng2;
    }

    @Override // defpackage.InterfaceC1276Mg2
    public final InterfaceC1484Og2 b() {
        return this.P;
    }

    @Override // defpackage.InterfaceC4258fm2
    public final AbstractC5061im2 d() {
        return this.Q;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.InterfaceC4258fm2
    public final AbstractC5061im2 e(AbstractC5061im2 abstractC5061im2, AbstractC5061im2 abstractC5061im3, AbstractC5061im2 abstractC5061im4) {
        if (this.P.c(((C1380Ng2) abstractC5061im3).c, ((C1380Ng2) abstractC5061im4).c)) {
            return abstractC5061im3;
        }
        return null;
    }

    @Override // defpackage.InterfaceC4258fm2
    public final void f(AbstractC5061im2 abstractC5061im2) {
        this.Q = (C1380Ng2) abstractC5061im2;
    }

    @Override // defpackage.InterfaceC2232Vl2
    public final Object getValue() {
        return ((C1380Ng2) AbstractC0757Hg2.t(this.Q, this)).c;
    }

    @Override // defpackage.InterfaceC6123mk1
    public final void setValue(Object obj) {
        AbstractC0133Bg2 abstractC0133Bg2K;
        C1380Ng2 c1380Ng2 = (C1380Ng2) AbstractC0757Hg2.i(this.Q);
        if (this.P.c(c1380Ng2.c, obj)) {
            return;
        }
        C1380Ng2 c1380Ng3 = this.Q;
        synchronized (AbstractC0757Hg2.b) {
            abstractC0133Bg2K = AbstractC0757Hg2.k();
            ((C1380Ng2) AbstractC0757Hg2.o(c1380Ng3, this, abstractC0133Bg2K, c1380Ng2)).c = obj;
        }
        AbstractC0757Hg2.n(abstractC0133Bg2K, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((C1380Ng2) AbstractC0757Hg2.i(this.Q)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        C8770wd3 c8770wd3 = C8770wd3.X;
        InterfaceC1484Og2 interfaceC1484Og2 = this.P;
        if (AbstractC2894ag3.b(interfaceC1484Og2, c8770wd3)) {
            i2 = 0;
        } else if (AbstractC2894ag3.b(interfaceC1484Og2, H53.Y)) {
            i2 = 1;
        } else {
            if (!AbstractC2894ag3.b(interfaceC1484Og2, C0675Gm0.b0)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
