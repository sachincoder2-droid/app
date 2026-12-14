package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: hO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4687hO0 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    public /* synthetic */ C4687hO0(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        C7974tf1 c7974tf1;
        switch (this.O) {
            case 0:
                if (i != -1 && (c7974tf1 = ((AbstractC6293nO0) this.P).Q) != null) {
                    c7974tf1.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) this.P).m(i);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i = this.O;
    }
}
