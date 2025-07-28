package com.hand.demo.app.service.impl;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import com.hand.demo.app.service.Image49791Service;
import org.springframework.stereotype.Service;
import com.hand.demo.domain.entity.Image49791;
import com.hand.demo.domain.repository.Image49791Repository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 图片表(Image49791)应用服务
 *
 * @author
 * @since 2025-07-24 15:34:25
 */
@Service
public class Image49791ServiceImpl implements Image49791Service {

    @Autowired
    private Image49791Repository image49791Repository;

    @Override
    public Page<Image49791> selectList(PageRequest pageRequest, Image49791 image49791) {
        return PageHelper.doPageAndSort(pageRequest, () -> image49791Repository.selectList(image49791));
    }

    @Override
    public void saveData(List<Image49791> image49791s) {
        List<Image49791> insertList = image49791s.stream().filter(line -> line.getId() == null).collect(Collectors.toList());
        List<Image49791> updateList = image49791s.stream().filter(line -> line.getId() != null).collect(Collectors.toList());
        image49791Repository.batchInsertSelective(insertList);
        image49791Repository.batchUpdateByPrimaryKeySelective(updateList);
    }

    @Override
    public List<Image49791> queryByUserId(Long userId) {
        //新建一个图片
        Image49791 image49791 = new Image49791();

        image49791.setUserId(userId);
        return image49791Repository.selectList(image49791);
    }

    @Override
    public void view(Long id) {
        Image49791 image49791 = image49791Repository.selectByPrimary(id);

        // 增加查看次数
        Integer currentView = image49791.getView();
        image49791.setView(currentView == null ? 1 : currentView + 1);

        image49791Repository.updateByPrimaryKey(image49791);
    }

    @Override
    public void download(Long id) {
        Image49791 image49791 = image49791Repository.selectByPrimary(id);

        // 增加下载次数
        Integer currentDownload = image49791.getDownloadcount();
        image49791.setDownloadcount(currentDownload == null ? 1 : currentDownload + 1);

        image49791Repository.updateByPrimaryKey(image49791);
    }



}