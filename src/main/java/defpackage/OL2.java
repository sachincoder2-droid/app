package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class OL2 extends AbstractC1465Oc {
    public final View n0;
    public final C1923Sm1 o0;
    public KX1 p0;
    public InterfaceC0139Bi0 q0;
    public InterfaceC0139Bi0 r0;
    public InterfaceC0139Bi0 s0;

    public OL2(Context context, InterfaceC0139Bi0 interfaceC0139Bi0, C7104qQ c7104qQ, LX1 lx1, int i, InterfaceC1443Nw1 interfaceC1443Nw1) {
        View view = (View) interfaceC0139Bi0.k(context);
        C1923Sm1 c1923Sm1 = new C1923Sm1();
        super(context, c7104qQ, i, c1923Sm1, view, interfaceC1443Nw1);
        this.n0 = view;
        this.o0 = c1923Sm1;
        setClipChildren(false);
        String strValueOf = String.valueOf(i);
        Object objD = lx1 != null ? lx1.d(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objD instanceof SparseArray ? (SparseArray) objD : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (lx1 != null) {
            setSavableRegistryEntry(lx1.a(strValueOf, new NL2(this, 0)));
        }
        C3673dc c3673dc = C3673dc.U;
        this.q0 = c3673dc;
        this.r0 = c3673dc;
        this.s0 = c3673dc;
    }

    public static final void l(OL2 ol2) {
        ol2.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(KX1 kx1) {
        KX1 kx2 = this.p0;
        if (kx2 != null) {
            ((C2231Vl1) kx2).B();
        }
        this.p0 = kx1;
    }

    public final C1923Sm1 getDispatcher() {
        return this.o0;
    }

    public final InterfaceC0139Bi0 getReleaseBlock() {
        return this.s0;
    }

    public final InterfaceC0139Bi0 getResetBlock() {
        return this.r0;
    }

    public /* bridge */ /* synthetic */ L getSubCompositionView() {
        return null;
    }

    public final InterfaceC0139Bi0 getUpdateBlock() {
        return this.q0;
    }

    public View getViewRoot() {
        return this;
    }

    public final void setReleaseBlock(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.s0 = interfaceC0139Bi0;
        setRelease(new NL2(this, 1));
    }

    public final void setResetBlock(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.r0 = interfaceC0139Bi0;
        setReset(new NL2(this, 2));
    }

    public final void setUpdateBlock(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.q0 = interfaceC0139Bi0;
        setUpdate(new NL2(this, 3));
    }
}
