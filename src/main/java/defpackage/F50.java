package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class F50 extends AbstractC9167y63 {
    public final TextView b;
    public final C9159y50 c;
    public boolean d = true;

    public F50(TextView textView) {
        this.b = textView;
        this.c = new C9159y50(textView);
    }

    @Override // defpackage.AbstractC9167y63
    public final InputFilter[] c(InputFilter[] inputFilterArr) {
        if (!this.d) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof C9159y50) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            C9159y50 c9159y50 = this.c;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = c9159y50;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == c9159y50) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // defpackage.AbstractC9167y63
    public final void h(boolean z) {
        if (z) {
            k();
        }
    }

    @Override // defpackage.AbstractC9167y63
    public final void i(boolean z) {
        this.d = z;
        k();
        TextView textView = this.b;
        textView.setFilters(c(textView.getFilters()));
    }

    public final void k() {
        TextView textView = this.b;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.d) {
            if (!(transformationMethod instanceof J50) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new J50(transformationMethod);
            }
        } else if (transformationMethod instanceof J50) {
            transformationMethod = ((J50) transformationMethod).a;
        }
        textView.setTransformationMethod(transformationMethod);
    }
}
