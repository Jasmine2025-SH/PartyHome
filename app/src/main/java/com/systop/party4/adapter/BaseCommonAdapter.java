package com.systop.party4.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import java.util.List;

public abstract class BaseCommonAdapter<T> extends BaseAdapter {

    protected Context context;
    protected List<T> dataList;
    protected int layoutId;
    protected LayoutInflater inflater;

    public BaseCommonAdapter(Context context, int layoutId, List<T> dataList) {
        this.context = context;
        this.layoutId = layoutId;
        this.dataList = dataList;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return dataList != null ? dataList.size() : 0;
    }

    @Override
    public T getItem(int position) {
        return dataList != null && position >= 0 && position < dataList.size()
                ? dataList.get(position)
                : null;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder = ViewHolder.get(context, convertView, parent, layoutId, position);
        convert(holder, getItem(position), position);
        return holder.getConvertView();
    }

    protected abstract void convert(ViewHolder holder, T item, int position);

    public void setDataList(List<T> dataList) {
        this.dataList = dataList;
        notifyDataSetChanged();
    }

    public List<T> getDataList() {
        return dataList;
    }
}
