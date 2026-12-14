package defpackage;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: sX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7667sX extends AbstractC6212n50 {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Object c;

    public C7667sX(C9126xy1 c9126xy1, C6666om0 c6666om0) {
        this.b = c9126xy1;
        this.c = c6666om0;
    }

    @Override // defpackage.AbstractC6212n50
    public void a() {
        switch (this.a) {
            case 0:
                ((C6666om0) this.c).P = D03.a;
                break;
        }
    }

    @Override // defpackage.AbstractC6212n50
    public final void b() {
        InputFilter[] filters;
        int length;
        switch (this.a) {
            case 0:
                ((InterfaceC6123mk1) this.b).setValue(Boolean.TRUE);
                ((C6666om0) this.c).P = new C1039Jz0(true);
                break;
            default:
                TextView textView = (TextView) ((WeakReference) this.b).get();
                InputFilter inputFilter = (InputFilter) ((WeakReference) this.c).get();
                if (inputFilter != null && textView != null && (filters = textView.getFilters()) != null) {
                    for (InputFilter inputFilter2 : filters) {
                        if (inputFilter2 == inputFilter) {
                            if (textView.isAttachedToWindow()) {
                                CharSequence text = textView.getText();
                                C6748p50 c6748p50A = C6748p50.a();
                                if (text == null) {
                                    length = 0;
                                } else {
                                    c6748p50A.getClass();
                                    length = text.length();
                                }
                                CharSequence charSequenceG = c6748p50A.g(0, length, 0, text);
                                if (text != charSequenceG) {
                                    int selectionStart = Selection.getSelectionStart(charSequenceG);
                                    int selectionEnd = Selection.getSelectionEnd(charSequenceG);
                                    textView.setText(charSequenceG);
                                    if (charSequenceG instanceof Spannable) {
                                        Spannable spannable = (Spannable) charSequenceG;
                                        if (selectionStart >= 0 && selectionEnd >= 0) {
                                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                                        } else if (selectionStart >= 0) {
                                            Selection.setSelection(spannable, selectionStart);
                                        } else if (selectionEnd >= 0) {
                                            Selection.setSelection(spannable, selectionEnd);
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    break;
                }
                break;
        }
    }

    public C7667sX(TextView textView, C9159y50 c9159y50) {
        this.b = new WeakReference(textView);
        this.c = new WeakReference(c9159y50);
    }
}
