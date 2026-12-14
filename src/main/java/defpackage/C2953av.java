package defpackage;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: av, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2953av implements InterfaceC2681Zu {
    public final Matrix O = new Matrix();
    public final int[] P = new int[2];

    @Override // defpackage.InterfaceC2681Zu
    public void c(View view, float[] fArr) {
        Matrix matrix = this.O;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.P;
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i, iArr[1] - i2);
        AbstractC4738ha3.g(matrix, fArr);
    }
}
