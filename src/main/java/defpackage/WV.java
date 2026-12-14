package defpackage;

import android.database.Cursor;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class WV extends Filter {
    public VV a;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return ((ViewOnClickListenerC7479ro2) this.a).c((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        String string;
        Cursor cursorG;
        ViewOnClickListenerC7479ro2 viewOnClickListenerC7479ro2 = (ViewOnClickListenerC7479ro2) this.a;
        if (charSequence == null) {
            string = "";
        } else {
            viewOnClickListenerC7479ro2.getClass();
            string = charSequence.toString();
        }
        SearchView searchView = viewOnClickListenerC7479ro2.Y;
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                cursorG = viewOnClickListenerC7479ro2.g(viewOnClickListenerC7479ro2.Z, string);
                if (cursorG != null) {
                    cursorG.getCount();
                } else {
                    cursorG = null;
                }
            } catch (RuntimeException unused) {
            }
        } else {
            cursorG = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorG != null) {
            filterResults.count = cursorG.getCount();
            filterResults.values = cursorG;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        VV vv = this.a;
        Cursor cursor = ((MV) vv).Q;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((ViewOnClickListenerC7479ro2) vv).b((Cursor) obj);
    }
}
