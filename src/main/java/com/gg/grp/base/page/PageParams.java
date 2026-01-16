package com.gg.grp.base.page;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 有分页的接参基类
 * @author 123
 * @param <T> 参数要查询的主表的实体类，用于在service中生成对应的{@link Page<T> Page}对象
 */
@Data
@Schema(description = "通用分页参数")
public class PageParams<T> {

    /**
     * 当前页
     */
    @Schema(description = "当前页", example = "1")
    private Long current;

    /**
     * 页数
     */
    @Schema(description = "页数")
    private Long pageNum;

    /**
     * 页总行数（每页大小）
     */
    @Schema(description = "每页显示条数，默认 20", example = "20")
    private Long pageSize;

    /**
     * 分页对象
     */
    private Page<T> page;

    public PageParams() {
    }


    public PageParams(Long current, Long size) {
        this.current = current;
        this.pageSize = size;
    }

    public void setPages(Long pages) {
        this.pageNum = pages;
        setCurrent((pages).longValue());
    }

    public void setPageNum(Long pageNum) {
        setPageSize(pageNum.longValue());
    }

    /**
     * 根据传入的泛型被指定为目标实体类的Wrapper生成Page对象
     * @param wrapper 包含目标实体类的Wrapper
     * @param <M> 目标实体类
     * @return 泛型指定为目标实体类的Page对象
     */
    public <M> Page<M> getPage(Wrapper<M> wrapper){
        return new Page<>(this.current == null ? 1L : this.current,
                this.pageSize == null ? 20L : this.pageSize);
    }

    /**
     * 根据传入的泛型被指定为目标实体类的Class生成Page对象
     * @param modelClass 包含目标实体类的Class
     * @param <M> 目标实体类
     * @return 泛型指定为目标实体类的Page对象
     */
    public <M> Page<M> getPage(Class<M> modelClass){
        return new Page<>(this.current == null ? 1L : this.current,
                this.pageSize == null ? 20L : this.pageSize);
    }

    public void setOrderBy(String orderByString){
        if (null == page){
            getPage();
        }
        page.addOrder(OrderItem.asc(orderByString));
    }

    /**
     * 根据在子类中声明的实体类生成Page对象
     * @return 泛型指定为在子类中声明实体类的Page对象
     */
    public Page<T> getPage(){
        if (null == page){
            page = new Page<>(this.current == null ? 1L : this.current,
                    this.pageSize == null ? 20L : this.pageSize);
        }
        return page;
    }

    public Long getTotal(){
        return page != null ? page.getTotal() : 0L;
    }
}

