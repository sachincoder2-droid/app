package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class U12 implements TextWatcher {
    public final /* synthetic */ SearchView O;

    public U12(SearchView searchView) {
        this.O = searchView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        SearchView searchView = this.O;
        Editable text = searchView.g0.getText();
        searchView.M0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        searchView.t(!zIsEmpty);
        int i4 = 8;
        if (searchView.L0 && !searchView.E0 && zIsEmpty) {
            searchView.l0.setVisibility(8);
            i4 = 0;
        }
        searchView.n0.setVisibility(i4);
        searchView.p();
        searchView.s();
        charSequence.toString();
        searchView.getClass();
    }
}
