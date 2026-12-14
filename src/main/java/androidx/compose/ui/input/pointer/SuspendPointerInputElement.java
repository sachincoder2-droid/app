package androidx.compose.ui.input.pointer;

import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.C3738dq2;
import defpackage.InterfaceC0555Fi0;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;", "Lhi1;", "Ldq2;", "ui_release"}, k = 1, mv = {1, 8, 0})
public final class SuspendPointerInputElement extends AbstractC4776hi1 {
    public final Object b;
    public final Object c;
    public final Object[] d;
    public final InterfaceC0555Fi0 e;

    public SuspendPointerInputElement(Object obj, Object obj2, Object[] objArr, InterfaceC0555Fi0 interfaceC0555Fi0, int i) {
        obj = (i & 1) != 0 ? null : obj;
        obj2 = (i & 2) != 0 ? null : obj2;
        objArr = (i & 4) != 0 ? null : objArr;
        this.b = obj;
        this.c = obj2;
        this.d = objArr;
        this.e = interfaceC0555Fi0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        if (!AbstractC2894ag3.b(this.b, suspendPointerInputElement.b) || !AbstractC2894ag3.b(this.c, suspendPointerInputElement.c)) {
            return false;
        }
        Object[] objArr = this.d;
        if (objArr != null) {
            Object[] objArr2 = suspendPointerInputElement.d;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (suspendPointerInputElement.d != null) {
            return false;
        }
        return this.e == suspendPointerInputElement.e;
    }

    public final int hashCode() {
        Object obj = this.b;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.c;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.d;
        return this.e.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new C3738dq2(this.b, this.c, this.d, this.e);
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C3738dq2 c3738dq2 = (C3738dq2) abstractC2902ai1;
        Object obj = c3738dq2.b0;
        Object obj2 = this.b;
        boolean z = !AbstractC2894ag3.b(obj, obj2);
        c3738dq2.b0 = obj2;
        Object obj3 = c3738dq2.c0;
        Object obj4 = this.c;
        if (!AbstractC2894ag3.b(obj3, obj4)) {
            z = true;
        }
        c3738dq2.c0 = obj4;
        Object[] objArr = c3738dq2.d0;
        Object[] objArr2 = this.d;
        if (objArr != null && objArr2 == null) {
            z = true;
        }
        if (objArr == null && objArr2 != null) {
            z = true;
        }
        boolean z2 = (objArr == null || objArr2 == null || Arrays.equals(objArr2, objArr)) ? z : true;
        c3738dq2.d0 = objArr2;
        if (z2) {
            c3738dq2.S0();
        }
        c3738dq2.e0 = this.e;
    }
}
