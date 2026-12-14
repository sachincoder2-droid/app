package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class Z12 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ SearchView O;

    public Z12(SearchView searchView) {
        this.O = searchView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.O.l(i);
    }
}
