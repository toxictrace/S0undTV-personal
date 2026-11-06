package p408s;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p417t.AbstractC7298d;

/* JADX INFO: renamed from: s.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7168h implements Iterator {

    /* JADX INFO: renamed from: n */
    private int f31211n;

    /* JADX INFO: renamed from: o */
    private int f31212o;

    /* JADX INFO: renamed from: p */
    private boolean f31213p;

    public AbstractC7168h(int i8) {
        this.f31211n = i8;
    }

    /* JADX INFO: renamed from: c */
    protected abstract Object mo33794c(int i8);

    /* JADX INFO: renamed from: d */
    protected abstract void mo33795d(int i8);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f31212o < this.f31211n;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objMo33794c = mo33794c(this.f31212o);
        this.f31212o++;
        this.f31213p = true;
        return objMo33794c;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f31213p) {
            AbstractC7298d.m34311b("Call next() before removing an element.");
        }
        int i8 = this.f31212o - 1;
        this.f31212o = i8;
        mo33795d(i8);
        this.f31211n--;
        this.f31213p = false;
    }
}
