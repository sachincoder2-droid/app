package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* JADX INFO: loaded from: classes.dex */
public abstract class MV extends BaseAdapter implements Filterable, VV {
    public boolean O;
    public boolean P;
    public Cursor Q;
    public int R;
    public KV S;
    public LV T;
    public WV U;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.Q;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                KV kv = this.S;
                if (kv != null) {
                    cursor2.unregisterContentObserver(kv);
                }
                LV lv = this.T;
                if (lv != null) {
                    cursor2.unregisterDataSetObserver(lv);
                }
            }
            this.Q = cursor;
            if (cursor != null) {
                KV kv2 = this.S;
                if (kv2 != null) {
                    cursor.registerContentObserver(kv2);
                }
                LV lv2 = this.T;
                if (lv2 != null) {
                    cursor.registerDataSetObserver(lv2);
                }
                this.R = cursor.getColumnIndexOrThrow("_id");
                this.O = true;
                notifyDataSetChanged();
            } else {
                this.R = -1;
                this.O = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.O || (cursor = this.Q) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.O) {
            return null;
        }
        this.Q.moveToPosition(i);
        if (view == null) {
            ViewOnClickListenerC7479ro2 viewOnClickListenerC7479ro2 = (ViewOnClickListenerC7479ro2) this;
            view = viewOnClickListenerC7479ro2.X.inflate(viewOnClickListenerC7479ro2.W, viewGroup, false);
        }
        a(view, this.Q);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.U == null) {
            WV wv = new WV();
            wv.a = this;
            this.U = wv;
        }
        return this.U;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.O || (cursor = this.Q) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.Q;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.O && (cursor = this.Q) != null && cursor.moveToPosition(i)) {
            return this.Q.getLong(this.R);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.O) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.Q.moveToPosition(i)) {
            throw new IllegalStateException(AbstractC6494o8.j("couldn't move cursor to position ", i));
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.Q);
        return view;
    }
}
